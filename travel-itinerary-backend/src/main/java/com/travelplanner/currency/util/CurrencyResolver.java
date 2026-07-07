package com.travelplanner.currency.util;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CurrencyResolver {

    private static final Map<String, String> COUNTRY_TO_CURRENCY_MAP = new HashMap<>();

    static {
        // Common mappings
        COUNTRY_TO_CURRENCY_MAP.put("INDIA", "INR");
        COUNTRY_TO_CURRENCY_MAP.put("USA", "USD");
        COUNTRY_TO_CURRENCY_MAP.put("UNITED STATES", "USD");
        COUNTRY_TO_CURRENCY_MAP.put("UK", "GBP");
        COUNTRY_TO_CURRENCY_MAP.put("UNITED KINGDOM", "GBP");
        COUNTRY_TO_CURRENCY_MAP.put("JAPAN", "JPY");
        COUNTRY_TO_CURRENCY_MAP.put("AUSTRALIA", "AUD");
        COUNTRY_TO_CURRENCY_MAP.put("CANADA", "CAD");
        
        // Eurozone
        COUNTRY_TO_CURRENCY_MAP.put("FRANCE", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("GERMANY", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("ITALY", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("SPAIN", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("PORTUGAL", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("NETHERLANDS", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("BELGIUM", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("GREECE", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("AUSTRIA", "EUR");
        COUNTRY_TO_CURRENCY_MAP.put("IRELAND", "EUR");

        // Others
        COUNTRY_TO_CURRENCY_MAP.put("SWITZERLAND", "CHF");
        COUNTRY_TO_CURRENCY_MAP.put("CHINA", "CNY");
        COUNTRY_TO_CURRENCY_MAP.put("SOUTH KOREA", "KRW");
        COUNTRY_TO_CURRENCY_MAP.put("BRAZIL", "BRL");
        COUNTRY_TO_CURRENCY_MAP.put("MEXICO", "MXN");
        COUNTRY_TO_CURRENCY_MAP.put("SOUTH AFRICA", "ZAR");
        COUNTRY_TO_CURRENCY_MAP.put("NEW ZEALAND", "NZD");
        COUNTRY_TO_CURRENCY_MAP.put("SINGAPORE", "SGD");
        COUNTRY_TO_CURRENCY_MAP.put("UNITED ARAB EMIRATES", "AED");
        COUNTRY_TO_CURRENCY_MAP.put("UAE", "AED");
    }

    public String resolveCurrency(String countryName) {
        if (countryName == null || countryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Country name cannot be empty");
        }
        
        String normalizedCountry = countryName.trim().toUpperCase();
        String currency = COUNTRY_TO_CURRENCY_MAP.get(normalizedCountry);
        
        if (currency == null) {
            throw new IllegalArgumentException("Unsupported destination country: " + countryName + ". Currency mapping not found.");
        }
        
        return currency;
    }
}
