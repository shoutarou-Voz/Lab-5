package test;

import manager.UserManager;

/**
 * BÀI 2 + BÀI 3: Lớp test chạy thử các phương thức của UserManager
 */
public class UserTest {

    public static void main(String[] args) {

        UserManager um = new UserManager();

        // ========== BÀI 2: Test CRUD ==========

        System.out.println("========== BÀI 2: CRUD ==========");

        System.out.println("\n--- findAll() ---");
        um.findAll();

        System.out.println("\n--- create() ---");
        um.create();

        System.out.println("\n--- findById('U10') ---");
        um.findById("U10");

        System.out.println("\n--- update() ---");
        um.update();

        System.out.println("\n--- findById('U10') sau update ---");
        um.findById("U10");

        // Bỏ comment dòng dưới nếu muốn test xóa
        // System.out.println("\n--- deleteById('U10') ---");
        // um.deleteById("U10");

        // ========== BÀI 3: Tìm kiếm theo email ==========

        System.out.println("\n========== BÀI 3: Tìm kiếm ==========");
        um.findByEmailSuffix();

        // ========== YÊU CẦU AI: Kiểm tra validation ==========

        System.out.println("\n========== AI: Validation Email & SĐT ==========");

        // Test email
        String[] emails = {
            "test@fpt.edu.vn",
            "nguyenvana@gmail.com",
            "invalid-email",
            "no-at-sign.com",
            ""
        };
        System.out.println("--- Kiểm tra Email ---");
        for (String email : emails) {
            System.out.println("[" + email + "] → "
                    + (um.isValidEmail(email) ? "Hợp lệ" : "Không hợp lệ"));
        }

        // Test số điện thoại
        String[] phones = {
            "0912345678",   // Vinaphone - hợp lệ
            "0336789012",   // Viettel - hợp lệ
            "0766789012",   // Vietnamobile - hợp lệ
            "1234567890",   // Không bắt đầu đúng - không hợp lệ
            "09123456789",  // 11 số - không hợp lệ
            ""
        };
        System.out.println("--- Kiểm tra SĐT Việt Nam ---");
        for (String phone : phones) {
            System.out.println("[" + phone + "] → "
                    + (um.isValidVietnamesePhone(phone) ? "Hợp lệ" : "Không hợp lệ"));
        }
    }
}
