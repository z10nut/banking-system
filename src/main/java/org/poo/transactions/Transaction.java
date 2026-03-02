package org.poo.transactions;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.fileio.CommandInput;

import java.util.List;

/**
 * Represents a financial transaction within the banking system.
 * This class contains details about the transaction including amount, accounts involved,
 * and other necessary information for processing and tracking transactions.
 */
@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Transaction {
    private String amount;
    private double onlinePaymentAmount;
    private String account;
    private String card;
    private String cardHolder;
    private String commerciant;
    private String description;
    private String senderIBAN;
    private String receiverIBAN;
    private String currency;
    private List<String> involvedAccounts;
    private String transferType;
    private Integer timestamp;

    /**
     * Creates a transaction for a new account.
     * This method sets the description and timestamp for the account creation transaction.
     *
     * @param command The command input containing the necessary details for the transaction.
     */
    public void createAccountTransaction(final CommandInput command) {
        this.setTimestamp(command.getTimestamp());
        this.setDescription("New account created");
    }
}
