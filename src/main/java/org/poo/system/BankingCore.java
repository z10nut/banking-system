package org.poo.system;

import org.poo.accounts.Account;
import org.poo.exchange.ConversionRate;
import org.poo.exchange.ExchangeRate;
import org.poo.fileio.CommandInput;
import org.poo.fileio.ExchangeInput;
import org.poo.fileio.UserInput;
import org.poo.user.User;
import java.util.ArrayList;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents the core banking system, which holds the users, commands, and exchange rates.
 * It provides functionality to manage users, commands, and currency conversions.
 */
@Data
@NoArgsConstructor
public class BankingCore {
    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<CommandInput> commands = new ArrayList<>();
    private ArrayList<ExchangeRate> exchangeRates = new ArrayList<>();
    private ConversionRate conversionRate = new ConversionRate(exchangeRates);

    /**
     * Sets the commands for the banking system from an array of CommandInput.
     *
     * @param input Array of CommandInput representing the commands.
     */
    public void setCommands(final CommandInput[] input) {
        for (CommandInput command : input) {
            this.commands.add(command);
        }
    }

    /**
     * Sets the users for the banking system from an array of UserInput.
     *
     * @param input Array of UserInput representing the users.
     */
    public void setUsers(final UserInput[] input) {
        for (UserInput user : input) {
            User newUser = new User();
            newUser.setFirstName(user.getFirstName());
            newUser.setLastName(user.getLastName());
            newUser.setEmail(user.getEmail());
            users.add(newUser);
        }
    }

    /**
     * Sets the exchange rates for the banking system from an array of ExchangeInput.
     *
     * @param input Array of ExchangeInput representing the exchange rates.
     */
    public void setExchangeRates(final ExchangeInput[] input) {
        for (ExchangeInput exchangeRate : input) {
            ExchangeRate newExchangeRate = new ExchangeRate();
            newExchangeRate.setFrom(exchangeRate.getFrom());
            newExchangeRate.setTo(exchangeRate.getTo());
            newExchangeRate.setRate(exchangeRate.getRate());
            exchangeRates.add(newExchangeRate);
        }
        this.conversionRate = new ConversionRate(exchangeRates);
    }

    /**
     * Checks if any account in the system cannot pay a split payment.
     * The amount to be paid is divided by the number of accounts involved in the payment.
     *
     * @param system The core banking system instance.
     * @param command The command containing payment details.
     * @return The IBAN of the account that cannot pay, or an empty string if all accounts can pay.
     */
    public String canPaySplitPayment(final BankingCore system, final CommandInput command) {
        String canPaySplitPayment = "";
        double amount = command.getAmount() / command.getAccounts().size();
        for (String accountSplitPayment : command.getAccounts()) {
            for (User user : system.getUsers()) {
                for (Account account : user.getAccounts()) {
                    if (account.getIBAN().equals(accountSplitPayment)) {
                        if (account.getCurrency().equals(command.getCurrency())) {
                            if (account.getBalance() < amount) {
                                canPaySplitPayment = accountSplitPayment;
                            }
                        } else {
                            double exchangeRate = system.getConversionRate().findConversionRate(account.getCurrency(), command.getCurrency());
                            if (account.getBalance() < amount * exchangeRate) {
                                canPaySplitPayment = accountSplitPayment;
                            }
                        }
                    }
                }
            }
        }
        return canPaySplitPayment;
    }
}
