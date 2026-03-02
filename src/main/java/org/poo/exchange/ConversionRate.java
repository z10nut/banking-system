package org.poo.exchange;

import java.util.ArrayList;

/**
 * Class for handling exchange rates and calculating currency conversions.
 */
public class ConversionRate {
    private ArrayList<ExchangeRate> extendedExchangeRates = new ArrayList<>();

    /**
     * Constructor that initializes the conversion rates and reverse rates.
     * @param exchangeRates A list of exchange rates to initialize the object with.
     */
    public ConversionRate(final ArrayList<ExchangeRate> exchangeRates) {
        for (ExchangeRate exchangeRate : exchangeRates) {
            this.extendedExchangeRates.add(exchangeRate);

            ExchangeRate reverseExchangeRate = new ExchangeRate();
            reverseExchangeRate.setTo(exchangeRate.getFrom());
            reverseExchangeRate.setFrom(exchangeRate.getTo());
            reverseExchangeRate.setRate(1 / exchangeRate.getRate());
            this.extendedExchangeRates.add(reverseExchangeRate);
        }
    }

    /**
     * Finds the conversion rate between two currencies.
     * @param from The currency to convert from.
     * @param to The currency to convert to.
     * @return The conversion rate.
     */
    public double findConversionRate(final String from, final String to) {
        return findConversionRate(from, to, 1.0, new ArrayList<>());
    }

    /**
     * Recursive helper method to find the conversion rate, considering intermediate currencies.
     * @param from The currency to convert from.
     * @param to The currency to convert to.
     * @param rate The current conversion rate.
     * @param visited A list of visited currencies to prevent cycles.
     * @return The conversion rate if found, or -1 if no valid conversion exists.
     */
    private double findConversionRate(final String from, final String to,
                                      final double rate, final ArrayList<String> visited) {
        if (from.equals(to)) {
            return rate;
        }

        visited.add(from);

        for (ExchangeRate exchangeRate : this.extendedExchangeRates) {
            if (exchangeRate.getFrom().equals(from) && !visited.contains(exchangeRate.getTo())) {
                double newRate = rate * exchangeRate.getRate();
                double conversionRate =
                        findConversionRate(exchangeRate.getTo(), to, newRate, visited);
                if (conversionRate != -1) {
                    return conversionRate;
                }
            }
        }

        visited.remove(from);
        return -1;
    }
}
