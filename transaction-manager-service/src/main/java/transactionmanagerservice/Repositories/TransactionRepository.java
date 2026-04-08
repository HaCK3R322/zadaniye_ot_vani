package transactionmanagerservice.Repositories;

import lombok.AllArgsConstructor;
import transactionmanagerservice.Entities.Transaction;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

@Repository
@AllArgsConstructor
public class TransactionRepository {
    private final JdbcTemplate jdbcTemplate;

    public void save(Transaction t) {
        jdbcTemplate.update(
                "INSERT INTO transactions (from_account_id, to_account_id, amount, status) VALUES (?, ?, ?, ?)",
                t.getFromAccountId(),
                t.getToAccountId(),
                t.getAmount(),
                t.getStatus()
        );
    }

    public Transaction findById(int id){
        return jdbcTemplate.queryForObject(
                "SELECT * FROM transactions WHERE id = ?",
                new Object[]{id},
                (rs, rowNum) -> new Transaction(
                        rs.getInt("id"),
                        rs.getInt("from_account_id"),
                        rs.getInt("to_account_id"),
                        rs.getBigDecimal("amount"),
                        rs.getString("status")
                )
        );
    }

    public List<Transaction> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM transactions",
                (rs, rowNum) -> new Transaction(
                        rs.getInt("id"),
                        rs.getInt("from_account_id"),
                        rs.getInt("to_account_id"),
                        rs.getBigDecimal("amount"),
                        rs.getString("status")
                )
        );
    }
}