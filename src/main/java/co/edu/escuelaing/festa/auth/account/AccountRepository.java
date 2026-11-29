package co.edu.escuelaing.festa.auth.account;

import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccountRepository extends JpaRepository<Account, UUID> {

    Optional<Account> findByEmailHash(byte[] emailHash);

    /**
     * Para el login: bloquea la fila de la cuenta hasta el fin de la transacción. Sin esto, N logins simultáneos
     * con contraseña errada leían el mismo contador de fallos y el tope de 5 intentos se volvía unos 5×N.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from Account a where a.emailHash = :emailHash")
    Optional<Account> findByEmailHashForUpdate(@Param("emailHash") byte[] emailHash);

    Optional<Account> findByGoogleSub(String googleSub);

    boolean existsByEmailHash(byte[] emailHash);
}
