package org.poo.commands;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.poo.fileio.CommandInput;
import org.poo.system.BankingCore;

public class PrintUsers implements Command {

    /**
     * Executes the "print users" command. This retrieves all users from the banking system
     * and adds them to the output array in a formatted JSON structure.
     *
     * @param bankingCore The core banking system containing all users.
     * @param command The command input containing metadata like the command type and timestamp.
     * @param output The array node where the result will be added.
     */
    @Override
    public void execute(BankingCore bankingCore, CommandInput command, ArrayNode output) {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode objectNode = mapper.createObjectNode();
        objectNode.put("command", command.getCommand());
        objectNode.set("output", mapper.valueToTree(bankingCore.getUsers()));
        objectNode.put("timestamp", command.getTimestamp());
        output.add(objectNode);
    }
}
