package dao;

import entity.User;
import utils.JpaUtils;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * BÀI 4: Lớp DAO xử lý truy vấn CSDL cho User
 */
public class UserDAO {

    private EntityManager em = JpaUtils.getEntityManager();

    /**
     * Thêm user mới vào CSDL
     */
    public User create(User user) {
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Cập nhật thông tin user
     */
    public User update(User user) {
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Xóa user theo Id
     */
    public User remove(String id) {
        User user = findById(id);
        if (user != null) {
            try {
                em.getTransaction().begin();
                em.remove(user);
                em.getTransaction().commit();
            } catch (Exception e) {
                em.getTransaction().rollback();
                e.printStackTrace();
            }
        }
        return user;
    }

    /**
     * Tìm user theo Id
     */
    public User findById(String id) {
        return em.find(User.class, id);
    }

    /**
     * Lấy tất cả users
     */
    public List<User> findAll() {
        String jpql = "SELECT o FROM User o";
        TypedQuery<User> query = em.createQuery(jpql, User.class);
        return query.getResultList();
    }
}
