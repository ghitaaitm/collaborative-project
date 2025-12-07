package org.collaborative.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests du Calculateur Financier")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Intérêt simple - Calcul standard")
    public void testSimpleInterest_Normal() {
        double interest = calculator.calculateSimpleInterest(1000, 5, 2);
        assertEquals(100.0, interest, 0.01);
    }

    @Test
    @DisplayName("Intérêt simple - Taux zéro")
    public void testSimpleInterest_ZeroRate() {
        double interest = calculator.calculateSimpleInterest(1000, 0, 2);
        assertEquals(0.0, interest);
    }

    @Test
    @DisplayName("Intérêt simple - Principal négatif")
    public void testSimpleInterest_NegativePrincipal() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateSimpleInterest(-1000, 5, 2);
        });
    }

    @Test
    @DisplayName("Intérêt composé - Calcul standard")
    public void testCompoundInterest_Normal() {
        double amount = calculator.calculateCompoundInterest(1000, 5, 2, 1);
        assertEquals(1102.5, amount, 0.01);
    }

    @Test
    @DisplayName("Intérêt composé - Composition mensuelle")
    public void testCompoundInterest_Monthly() {
        double amount = calculator.calculateCompoundInterest(1000, 5, 1, 12);
        assertTrue(amount > 1050);
    }

    @Test
    @DisplayName("Paiement prêt - Calcul standard")
    public void testLoanPayment_Normal() {
        double payment = calculator.calculateLoanPayment(200000, 5, 360);
        assertTrue(payment > 1000 && payment < 1200);
    }

    @Test
    @DisplayName("Profit - Profit positif")
    public void testProfit_Positive() {
        double profit = calculator.calculateProfit(100, 150);
        assertEquals(50.0, profit);
    }

    @Test
    @DisplayName("Pourcentage profit - 50% gain")
    public void testProfitPercentage_50Percent() {
        double percentage = calculator.calculateProfitPercentage(100, 150);
        assertEquals(50.0, percentage, 0.01);
    }
}