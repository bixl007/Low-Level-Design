// Singleton Design Pattern (Creational)
//
// What: A class has only ONE object, and everyone shares it.
// When: Cache, logger, configuration, connection pool.
// How:  1. Private constructor, so nobody else can use new
//       2. Static variable that holds the one object
//       3. Static getInstance() method that returns it
//
// Quick revision (lazy = the object is created only when first needed):
//
//   Version             Lazy?  Thread-safe?  Remember
//   1. Lazy             Yes    No            Breaks with many threads
//   2. Synchronized     Yes    Yes           Slow, locks on every call
//   3. Double-Checked   Yes    Yes           Fast, but needs volatile
//   4. Eager            No     Yes           Simple, may waste memory
//   5. Bill Pugh        Yes    Yes           Best choice when you need lazy
//   6. Enum             No     Yes           Safest and shortest
//   7. Static Block     No     Yes           Eager + exception handling

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

// 1. Lazy (NOT thread-safe)
// Creates the object on the first call.
// Problem: if two threads call it together, both see null and create two objects.
class LazySingleton {
    private static LazySingleton instance;

    // Private, so nobody outside can write: new LazySingleton()
    private LazySingleton() {
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }

        return instance;
    }
}

// 2. Synchronized (thread-safe)
// Same as Lazy, but only one thread can enter getInstance() at a time.
// Problem: slow, because every call takes the lock, even after the object exists.
class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
    }

    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }

        return instance;
    }
}

// 3. Double-Checked Locking (thread-safe)
// Takes the lock only while the object is not created yet. Later calls are fast.
class DoubleCheckedSingleton {
    // volatile stops other threads from seeing a half-built object
    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {
    }

    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) { // Check 1: skip the lock if the object exists
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) { // Check 2: another thread may have just created it
                    instance = new DoubleCheckedSingleton();
                }
            }
        }

        return instance;
    }
}

// 4. Eager (thread-safe)
// Creates the object as soon as the class is loaded and initialized.
// Problem: wastes memory if the object is never used.
class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton() {
    }

    public static EagerSingleton getInstance() {
        return instance;
    }
}

// 5. Bill Pugh (thread-safe)
// Keeps the object in an inner class. Java loads that inner class only when
// getInstance() is called, so it is lazy and needs no lock.
class BillPughSingleton {
    private BillPughSingleton() {
    }

    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

// 6. Enum (thread-safe)
// Java itself makes sure there is only one object. Even reflection and
// serialization cannot create a second one.
// Problem: an enum cannot extend another class.
enum EnumSingleton {
    INSTANCE;

    public void someMethod() {
        // Business logic goes here
    }
}

// 7. Static Block (thread-safe)
// Same as Eager, but we can use try-catch if creating the object fails.
class StaticBlockSingleton {
    private static final StaticBlockSingleton instance;

    private StaticBlockSingleton() {
    }

    static {
        try {
            instance = new StaticBlockSingleton();
        } catch (Exception e) {
            throw new RuntimeException("Exception occurred in creating singleton instance");
        }
    }

    public static StaticBlockSingleton getInstance() {
        return instance;
    }
}

// REAL-WORLD EXAMPLE: in-memory cache manager
//
// Without Singleton, everyone could create their own cache:
//
//     CacheManager cacheA = new CacheManager();
//     cacheA.put("user:42", userData);
//
//     CacheManager cacheB = new CacheManager();
//     cacheB.get("user:42"); // null, because cacheB is a different cache
//
// With Singleton (Enum version, below), everyone shares the same cache.
enum CacheManager {
    INSTANCE;

    private record CacheEntry(Object value, Instant expiry) {
        boolean isExpired() {
            return expiry != null && Instant.now().isAfter(expiry);
        }
    }

    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();

    public void put(String key, Object value, long ttlMillis) {
        Instant expiry = ttlMillis > 0 ? Instant.now().plusMillis(ttlMillis) : null;
        cache.put(key, new CacheEntry(value, expiry));
    }

    public void put(String key, Object value) {
        put(key, value, 0); // 0 = never expires
    }

    public String get(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null || entry.isExpired()) {
            cache.remove(key); // Remove it if expired
            return null;
        }
        return (String) entry.value();
    }

    public void remove(String key) {
        cache.remove(key);
    }

    public int size() {
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired());
        return cache.size();
    }
}

public class Main {
    public static void main(String[] args) {
        CacheManager cache1 = CacheManager.INSTANCE;
        CacheManager cache2 = CacheManager.INSTANCE;

        // Both cache1 and cache2 refer to the same instance
        System.out.println("Are both cache instances the same? " + (cache1 == cache2)); // true

        cache1.put("user:42", "John Doe", 5000); // 5 seconds TTL
        cache1.put("user:43", "Jane Doe");

        System.out.println("Cache size after adding user: " + cache2.size()); // 2, both users are already added
        System.out.println("Cache size after adding another user: " + cache2.size()); // 2
        System.out.println("Size of the cache: " + cache2.size()); // 2
    }
}
