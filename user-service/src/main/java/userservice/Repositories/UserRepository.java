package userservice.Repositories;

import userservice.Entities.User;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Классно, что ты смог разобраться с jdbc.
 * Давай попробуем перейти в сервисах теперь на JPA.
 * Поищи про аннтоацию @Query
 */
@Repository
@AllArgsConstructor
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    public User findById(int id){
        return jdbcTemplate.queryForObject(
            "SELECT * FROM users WHERE id = ?",
            new Object[]{id},
                    (rs, rowNum) -> new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("role"),
                            rs.getString("status"),
                            rs.getString("permissions")
                    )
        );
    }

    public List<User> findAll(){
        return jdbcTemplate.query(
                "SELECT * FROM users",
                (rs, rowNum) -> new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getString("status"),
                        rs.getString("permissions")
                )
        );
    }
}