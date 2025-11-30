package bankAccountApp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BankAccountTest {

    private Person dummyPerson() throws Exception {
        return new Person("John Doe;M;30;1.75;70.0;Brown;Blue;john@example.com");
    }

    @Test
    void depositMoney_validAmount_increasesBalance() throws Exception {
        BankAccount account = new BankAccount(100, 100, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(1000);
        account.depositMoney(50);
        assertEquals(150, account.getBalance());
    }

    @Test
    void depositMoney_negativeAmount_doesNothing() throws Exception {
        BankAccount account = new BankAccount(100, 100, "2024-01-01", dummyPerson());
        account.depositMoney(-20);
        assertEquals(100, account.getBalance());
    }

    @Test
    void withdrawMoney_validAmount_decreasesBalance() throws Exception {
        BankAccount account = new BankAccount(200, 200, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(1000);
        boolean result = account.withdrawMoney(50);
        assertTrue(result);
        assertEquals(150, account.getBalance());
        assertEquals(50, account.getAmountWithdrawn());
    }

    @Test
    void withdrawMoney_moreThanBalance_fails() throws Exception {
        BankAccount account = new BankAccount(100, 100, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(1000);
        boolean result = account.withdrawMoney(200);
        assertFalse(result);
        assertEquals(100, account.getBalance());
    }

    @Test
    void withdrawMoney_moreThanWithdrawLimit_fails() throws Exception {
        BankAccount account = new BankAccount(300, 50, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(40);  // limite à 40
        boolean result = account.withdrawMoney(50);
        assertFalse(result);
        assertEquals(50, account.getBalance());
    }

    @Test
    void withdrawMoney_cumulativeLimitExceeded_fails() throws Exception {
        BankAccount account = new BankAccount(300, 200, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(100);
        assertTrue(account.withdrawMoney(60));
        assertFalse(account.withdrawMoney(50));
        assertEquals(140, account.getBalance());
        assertEquals(60, account.getAmountWithdrawn());
    }

    @Test
    void withdrawMoney_negativeAmount_fails() throws Exception {
        BankAccount account = new BankAccount(300, 100, "2024-01-01", dummyPerson());
        account.setWithdrawLimit(1000);
        boolean result = account.withdrawMoney(-10);
        assertFalse(result);
        assertEquals(100, account.getBalance());
    }

    @Test
    void loadFromText_nonExistentFile_returnsZero() throws Exception {
        BankAccount account = new BankAccount();
        int loaded = account.loadFromText("chemin/inexistant.txt");

        assertEquals(0, loaded, "Aucun compte ne doit être chargé si le fichier n'existe pas");
    }
}
