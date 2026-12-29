package com.forgepay.forgepay.shared;


import com.forgepay.forgepay.exception.CurrencyMismatchException;
import org.junit.jupiter.api.Test;

import java.util.Currency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoneyUnitTests {

    private static final Currency USD = Currency.getInstance("USD");
    private static final Currency EUR = Currency.getInstance("EUR");

    @Test
    void shouldAddMoneyWithSameCurrency(){

        Money first = new Money(10000, USD);
        Money second = new Money(5000, USD);

        Money result = first.add(second);

        assertEquals(new Money(15000, USD), result);
    }

    @Test
    void shouldRejectAdditionWithDifferentCurrencies() {
        Money usd = new Money(10000, USD);
        Money eur = new Money(5000, EUR);

        assertThrows(
                CurrencyMismatchException.class,
                () -> usd.add(eur)
        );
    }

    @Test
    void shouldSubtractMoneyWithSameCurrency(){

        Money first = new Money(10000, USD);
        Money second = new Money(5000, USD);

        Money result = first.subtract(second);

        assertEquals(new Money(5000, USD), result);
    }

    @Test
    void shouldRejectSubtractionWithDifferentCurrencies() {
        Money usd = new Money(10000, USD);
        Money eur = new Money(5000, EUR);

        assertThrows(
                CurrencyMismatchException.class,
                () -> usd.subtract(eur)
        );
    }

    @Test
    void shouldSubtractMoneyWithSameCurrencyProducesNegativeAmount(){

        Money first = new Money(4000, USD);
        Money second = new Money(5000, USD);

        Money result = first.subtract(second);

        assertEquals(new Money(-1000, USD), result);
    }

    @Test
    void shouldSubtractMoneyWithSameCurrencyProducesZero(){

        Money first = new Money(5000, USD);
        Money second = new Money(5000, USD);

        Money result = first.subtract(second);

        assertEquals(new Money(0, USD), result);
    }

    @Test
    void shouldRejectAdditionCausingOverflow(){

        Money first = new Money(Long.MAX_VALUE, USD);
        Money second = new Money(1, USD);

        assertThrows(
                ArithmeticException.class,
                () -> first.add(second)
        );
    }

    @Test
    void shouldRejectSubtractionCausingUnderflow(){

        Money first = new Money(Long.MIN_VALUE, USD);
        Money second = new Money(1, USD);

        assertThrows(
                ArithmeticException.class,
                () -> first.subtract(second)
        );
    }

    @Test
    void shouldRejectNullCurrency(){

        assertThrows(
                NullPointerException.class,
                () -> new Money(1000, null)
        );
    }

    @Test
    void shouldNotModifyOperandsWhenAdding() {

        Money first = new Money(10000, USD);
        Money second = new Money(5000, USD);

        first.add(second);

        assertEquals(new Money(10000, USD), first);
        assertEquals(new Money(5000, USD), second);
    }

    @Test
    void shouldNotModifyOperandsWhenSubtracting() {
        Money first = new Money(10000, USD);
        Money second = new Money(5000, USD);

        first.subtract(second);

        assertEquals(new Money(10000, USD), first);
        assertEquals(new Money(5000, USD), second);
    }
}
