package org.poo.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.accounts.Account;
import org.poo.transactions.Transaction;

import java.util.ArrayList;

/**
 * Represents a user within the banking system. A user can have multiple accounts
 * and transactions associated with them. The user information includes personal
 * details such as the first name, last name, and email address.
 */
@Data
@NoArgsConstructor
public class User {
    private String firstName;
    private String lastName;
    private String email;
    private ArrayList<Account> accounts = new ArrayList<>();
    @JsonIgnore
    private ArrayList<Transaction> transactions = new ArrayList<>();
}
