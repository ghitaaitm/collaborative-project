package org.collaborative.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests Complémentaires pour Couverture Complète")
public class CalculatorCoverageTest {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    // ============= INTÉRÊT SIMPLE - TESTS MANQUANTS =============

    @Test
    @DisplayName("Intérêt simple - Taux négatif")
    public void testSimpleInterest_NegativeRate() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateSimpleInterest(1000, -5, 2);
        });
    }

    @Test
    @DisplayName("Intérêt simple - Temps négatif")
    public void testSimpleInterest_NegativeTime() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateSimpleInterest(1000, 5, -2);
        });
    }

    // ============= INTÉRÊT COMPOSÉ - TESTS MANQUANTS =============

    @Test
    @DisplayName("Intérêt composé - Principal négatif")
    public void testCompoundInterest_NegativePrincipal() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompoundInterest(-1000, 5, 2, 1);
        });
    }

    @Test
    @DisplayName("Intérêt composé - Taux négatif")
    public void testCompoundInterest_NegativeRate() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompoundInterest(1000, -5, 2, 1);
        });
    }

    @Test
    @DisplayName("Intérêt composé - Temps négatif")
    public void testCompoundInterest_NegativeTime() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompoundInterest(1000, 5, -2, 1);
        });
    }

    @Test
    @DisplayName("Intérêt composé - Fréquence zéro")
    public void testCompoundInterest_ZeroFrequency() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompoundInterest(1000, 5, 2, 0);
        });
    }

    @Test
    @DisplayName("Intérêt composé - Fréquence négative")
    public void testCompoundInterest_NegativeFrequency() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompoundInterest(1000, 5, 2, -1);
        });
    }

    // ============= PAIEMENT PRÊT - TESTS MANQUANTS =============

    @Test
    @DisplayName("Paiement prêt - Principal négatif")
    public void testLoanPayment_NegativePrincipal() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateLoanPayment(-200000, 5, 360);
        });
    }

    @Test
    @DisplayName("Paiement prêt - Taux négatif")
    public void testLoanPayment_NegativeRate() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateLoanPayment(200000, -5, 360);
        });
    }

    @Test
    @DisplayName("Paiement prêt - Mois zéro")
    public void testLoanPayment_ZeroMonths() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateLoanPayment(200000, 5, 0);
        });
    }

    @Test
    @DisplayName("Paiement prêt - Mois négatif")
    public void testLoanPayment_NegativeMonths() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateLoanPayment(200000, 5, -360);
        });
    }

    @Test
    @DisplayName("Paiement prêt - Taux zéro (cas spécial)")
    public void testLoanPayment_ZeroRate() {
        double payment = calculator.calculateLoanPayment(12000, 0, 12);
        assertEquals(1000.0, payment, 0.01);
    }

    // ============= PROFIT - TESTS MANQUANTS =============

    @Test
    @DisplayName("Profit - Prix d'achat négatif")
    public void testProfit_NegativeCostPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateProfit(-100, 150);
        });
    }

    @Test
    @DisplayName("Profit - Prix de vente négatif")
    public void testProfit_NegativeSellingPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateProfit(100, -150);
        });
    }

    @Test
    @DisplayName("Profit - Perte (vente < achat)")
    public void testProfit_Loss() {
        double profit = calculator.calculateProfit(150, 100);
        assertEquals(-50.0, profit);
    }

    @Test
    @DisplayName("Profit - Égalité (pas de profit/perte)")
    public void testProfit_Break_Even() {
        double profit = calculator.calculateProfit(100, 100);
        assertEquals(0.0, profit);
    }

    // ============= POURCENTAGE PROFIT - TESTS MANQUANTS =============

    @Test
    @DisplayName("Pourcentage profit - Prix d'achat zéro")
    public void testProfitPercentage_ZeroCostPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateProfitPercentage(0, 150);
        });
    }

    @Test
    @DisplayName("Pourcentage profit - Prix d'achat négatif")
    public void testProfitPercentage_NegativeCostPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateProfitPercentage(-100, 150);
        });
    }

    @Test
    @DisplayName("Pourcentage profit - Perte en pourcentage")
    public void testProfitPercentage_Loss() {
        double percentage = calculator.calculateProfitPercentage(150, 100);
        assertEquals(-33.33, percentage, 0.01);
    }

    @Test
    @DisplayName("Pourcentage profit - Aucun profit")
    public void testProfitPercentage_Break_Even() {
        double percentage = calculator.calculateProfitPercentage(100, 100);
        assertEquals(0.0, percentage, 0.01);
    }
}