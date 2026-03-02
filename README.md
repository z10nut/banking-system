# Banking System - Commands
This project contains multiple classes that implement commands for a banking 
system. Each class implements the Command interface and performs specific 
operations on users accounts and data.

## Implemented Commands
### 1. PayOnline
   * Processes online payments using a user's card. Verifies card status, currency compatibility, and sufficient funds.
### 2. DeleteCard
   * Deletes a card from a user's account and records the action as a transaction.
### 3. DeleteAccount
   * Deletes a user's account if the balance is zero, recording the operation in the transaction history.
### 4. CreateOneTimeCard
   * Creates a one-time-use card for a specific account and logs the creation as a transaction.
### 5. CreateCard
   * Adds a standard card to a user's account and logs the creation as a transaction.
### 6. CheckCardStatus
   * Checks the status of a card and freezes it if the account balance is below the minimum limit.
### 7. AddFunds
   * Adds funds to a specified account.
### 8. AddAccount
   * Creates a new account (classic or savings) for a user, generating an IBAN automatically.
### 9. PrintTransactions
   * Outputs all transactions for a user in JSON format, including detailed descriptions and timestamps.
### 10. SendMoney
   * Transfers money between two user accounts.
   * Validates the sender's balance and performs currency conversion if needed.
   * Logs the transfer as a transaction in both the sender’s and the receiver’s transaction history.
## System Structure
The banking system is managed by the BankingCore class, which stores all users and their associated accounts and transactions. Each user has a list of accounts (Account) and a transaction history (Transaction). Cards are managed at the account level.

### Command Interface
All commands implement the Command interface, which defines the execute() method. This method receives:

* BankingCore: the main system object.
* CommandInput: input data for the command.
* ArrayNode: stores the command's result in JSON format.