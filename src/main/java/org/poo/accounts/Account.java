package org.poo.accounts;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.poo.cards.Card;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@JsonPropertyOrder({ "IBAN"})
public class Account {
    @JsonIgnore
    private String alias;
    @JsonProperty("IBAN")
    private String IBAN;
    private double balance;
    private String currency;
    private String type;
    @JsonIgnore
    private double accountLimit;
    private ArrayList<Card> cards = new ArrayList<>();
}
