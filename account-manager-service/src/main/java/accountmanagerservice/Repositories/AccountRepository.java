package accountmanagerservice.Repositories;

import accountmanagerservice.Entities.Account;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class AccountRepository {
    private final JdbcTemplate jdbcTemplate;

    public Account findById(int id){
        return jdbcTemplate.queryForObject(
        "SELECT * FROM accounts WHERE id = ?",
            new Object[]{id},
                (rs, rowNum) -> new Account(
                    rs.getInt("id"),
                    rs.getBigDecimal("balance")
                )
        );
    }

    public List<Account> findAll(){
        return jdbcTemplate.query(
                "SELECT * FROM accounts",
                (rs, rowNum) -> new Account(
                        rs.getInt("id"),
                        rs.getBigDecimal("balance")
                )
        );
    }
}