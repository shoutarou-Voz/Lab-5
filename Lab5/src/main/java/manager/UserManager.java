package manager;

import entity.User;

import javax.persistence.*;
import java.util.List;
import java.util.regex.Pattern;

/**
 * BÀI 2: Lớp UserManager thực hiện các thao tác CRUD với JPA
 * BÀI 3: Thêm phương thức tìm kiếm theo email và role
 */
public class UserManager {

    // Khởi tạo theo hướng dẫn đề bài
    EntityManagerFactory factory = Persistence.createEntityManagerFactory("PolyOE");
    EntityManager em = factory.createEntityManager();

    // ==================== BÀI 2 ====================

    /**
     * Lấy tất cả user và in ra console
     */
    public void findAll() {
        String jpql = "SELECT o FROM User o";
        TypedQuery<User> query = em.createQuery(jpql, User.class);
        List<User> list = query.getResultList();
        list.forEach(user -> {
            String fullname = user.getFullname();
            boolean admin = user.getAdmin();
            System.out.println(fullname + ": " + admin);
        });
    }

    /**
     * Tìm user theo Id
     */
    public void findById(String id) {
        User user = em.find(User.class, id);
        if (user != null) {
            String fullname = user.getFullname();
            boolean admin = user.getAdmin();
            System.out.println(fullname + ": " + admin);
        } else {
            System.out.println("Không tìm thấy user với id: " + id);
        }
    }

    /**
     * Thêm user mới vào CSDL
     */
    public void create() {
        User user = new User("U10", "123", "teo@gmail.com", "Tèo", false);
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            System.out.println("Thêm user thành công: " + user.getId());
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Lỗi thêm user: " + e.getMessage());
        }
    }

    /**
     * Cập nhật thông tin user
     */
    public void update() {
        User user = em.find(User.class, "U10");
        if (user == null) {
            System.out.println("Không tìm thấy U10 để cập nhật");
            return;
        }
        user.setFullname("Nguyễn Văn Tèo");
        user.setEmail("teonv@gmail.com");
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
            System.out.println("Cập nhật user thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa user theo Id
     */
    public void deleteById(String id) {
        User user = em.find(User.class, id);
        if (user == null) {
            System.out.println("Không tìm thấy user để xóa: " + id);
            return;
        }
        try {
            em.getTransaction().begin();
            em.remove(user);
            em.getTransaction().commit();
            System.out.println("Xóa user thành công: " + id);
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.out.println("Lỗi xóa user: " + e.getMessage());
        }
    }

    // ==================== BÀI 3 ====================

    /**
     * Tìm user có email kết thúc bằng @fpt.edu.vn và không phải admin
     */
    public void findByEmailSuffix() {
        String jpql = "SELECT o FROM User o WHERE o.email LIKE :search AND o.admin = :role";
        TypedQuery<User> query = em.createQuery(jpql, User.class);
        query.setParameter("search", "%@fpt.edu.vn");
        query.setParameter("role", false);

        List<User> list = query.getResultList();
        System.out.println("=== Users có @fpt.edu.vn (không phải admin) ===");
        list.forEach(user ->
            System.out.println("Họ tên: " + user.getFullname() + " | Email: " + user.getEmail())
        );
    }

    // ==================== YÊU CẦU AI: Kiểm tra Email & SĐT Việt Nam ====================

    /**
     * Kiểm tra định dạng email hợp lệ
     * Quy tắc: phải có ký tự trước @, tên miền hợp lệ, TLD ít nhất 2 ký tự
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        String regex = "^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$";
        return Pattern.matches(regex, email);
    }

    /**
     * Kiểm tra số điện thoại Việt Nam hợp lệ
     * Quy tắc: 10 chữ số, bắt đầu bằng đầu số mạng Việt Nam (03x, 05x, 07x, 08x, 09x)
     */
    public boolean isValidVietnamesePhone(String phone) {
        if (phone == null || phone.isEmpty()) return false;
        String regex = "^(03[2-9]|058|056|059|07[06-9]|08[0-9]|09[0-9])\\d{7}$";
        return Pattern.matches(regex, phone);
    }
}
