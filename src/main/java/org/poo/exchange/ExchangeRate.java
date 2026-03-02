package org.poo.exchange;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents an exchange rate between two currencies.
 */
@Data
@NoArgsConstructor
public class ExchangeRate {
    private String from;
    private String to;
    private double rate;
}
