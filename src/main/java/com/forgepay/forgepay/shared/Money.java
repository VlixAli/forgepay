package com.forgepay.forgepay.shared;

import com.forgepay.forgepay.exception.CurrencyMismatchException;

import java.util.Currency;
import java.util.Objects;

public record Money(
        long amount,
        Currency currency
) {

    public Money {
        Objects.requireNonNull(currency, "Currency cannot be null");
    }

    public Money add(Money other){
        checkCurrency(other);

        return new Money(Math.addExact(amount, other.amount), currency);
    }

    public Money subtract(Money other){
        checkCurrency(other);

        return new Money(Math.subtractExact(amount, other.amount), currency);
    }

    private void checkCurrency(Money other) {
        if (!other.currency.equals(this.currency)){
            throw new CurrencyMismatchException("currency mismatch");
        }
    }

}
