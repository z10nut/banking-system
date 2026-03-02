package org.poo.commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;

/**
 * Represents a command that can be executed within the banking system.
 * Implementing classes should define the behavior of the command in the
 * {@link #execute(BankingCore, CommandInput, ArrayNode)} method.
 * This method is responsible for executing the command's logic and modifying
 * the banking system accordingly.
 *
 * <p>The command interacts with the core banking system, takes command input,
 * and modifies the output as necessary.</p>
 */
public interface Command {

    /**
     * Executes the specific command logic.
     * This method should define the command's behavior when invoked,
     * interacting with the core banking system, processing
     * the input data, and modifying the output accordingly.
     *
     * @param system The core banking system containing all users, accounts,
     *               and other relevant data.
     * @param command The command input containing metadata, such as user details,
     *                command parameters, and timestamp.
     * @param output The array node where the result will be added, typically in
     *               a structured JSON format.
     */
    public void execute(BankingCore system, CommandInput command, ArrayNode output);
}
