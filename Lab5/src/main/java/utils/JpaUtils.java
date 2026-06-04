package utils;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * BÀI 4: Lớp tiện ích cung cấp EntityManager cho toàn ứng dụng
 */
public class JpaUtils {

    // Tạo factory một lần dùng cho toàn ứng dụng
    private static EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("PolyOE");

    // Trả về EntityManager mới
    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }

    // Đóng factory khi ứng dụng dừng
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}
