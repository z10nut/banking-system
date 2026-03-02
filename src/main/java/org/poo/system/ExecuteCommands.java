package org.poo.system;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.commands.*;
import org.poo.fileio.CommandInput;

/**
 * Class responsible for executing a list of commands provided to the banking system.
 * The commands are executed in a specific order based on the type of command received.
 */
public class ExecuteCommands {

    /**
     * Executes a series of commands by calling the corresponding method for each command type.
     * The results of the command executions are added to the provided output ArrayNode.
     *
     * @param bankingCore The core banking system containing users, accounts, and other system data.
     * @param output The output ArrayNode where results of the executed commands are added.
     */
    public void executeCommands(final BankingCore bankingCore, final ArrayNode output) {
        for (CommandInput command : bankingCore.getCommands()) {
            switch (command.getCommand()) {
                case "printUsers":
                    PrintUsers printUsers = new PrintUsers();
                    printUsers.execute(bankingCore, command, output);
                    break;
                case "addAccount":
                    AddAccount addAccount = new AddAccount();
                    addAccount.execute(bankingCore, command, output);
                    break;
                case "createCard":
                    CreateCard createCard = new CreateCard();
                    createCard.execute(bankingCore, command, output);
                    break;
                case "addFunds":
                    AddFunds addFunds = new AddFunds();
                    addFunds.execute(bankingCore, command, output);
                    break;
                case "deleteAccount":
                    DeleteAccount deleteAccount = new DeleteAccount();
                    deleteAccount.execute(bankingCore, command, output);
                    break;
                case "createOneTimeCard":
                    CreateOneTimeCard createOneTimeCard = new CreateOneTimeCard();
                    createOneTimeCard.execute(bankingCore, command, output);
                    break;
                case "deleteCard":
                    DeleteCard deleteCard = new DeleteCard();
                    deleteCard.execute(bankingCore, command, output);
                    break;
                case "setMinimumBalance":
                    SetMinimumBalance setMinimumBalance = new SetMinimumBalance();
                    setMinimumBalance.execute(bankingCore, command, output);
                    break;
                case  "payOnline":
                    PayOnline payOnline = new PayOnline();
                    payOnline.execute(bankingCore, command, output);
                    break;
                case "sendMoney":
                    SendMoney sendMoney = new SendMoney();
                    sendMoney.execute(bankingCore, command, output);
                    break;
                case "setAlias":
                    SetAlias setAlias = new SetAlias();
                    setAlias.execute(bankingCore, command, output);
                    break;
                case "printTransactions":
                    PrintTransactions printTransactions = new PrintTransactions();
                    printTransactions.execute(bankingCore, command, output);
                    break;
                case "checkCardStatus":
                    CheckCardStatus checkCardStatus = new CheckCardStatus();
                    checkCardStatus.execute(bankingCore, command, output);
                    break;
                case "splitPayment":
                    SplitPayment splitPayment = new SplitPayment();
                    splitPayment.execute(bankingCore, command, output);
                    break;
                default:
                    break;
            }
        }
    }
}
