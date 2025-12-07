package org.collaborative.calculator;

/**
 * Calculateur financier pour les opérations courantes.
 */
public class Calculator {

    /**
     * Calcule l'intérêt simple.
     * Formule : I = P * R * T / 100
     */
    public double calculateSimpleInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Les paramètres ne peuvent pas être négatifs");
        }
        return (principal * rate * time) / 100.0;
    }

    /**
     * Calcule l'intérêt composé.
     * Formule : A = P(1 + r/100)^t
     */
    public double calculateCompoundInterest(double principal, double rate, double time, int frequency) {
        if (principal < 0 || rate < 0 || time < 0 || frequency <= 0) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        double amount = principal * Math.pow(1 + (rate / 100.0 / frequency), frequency * time);
        return amount;
    }

    /**
     * Calcule le paiement mensuel pour un prêt.
     */
    public double calculateLoanPayment(double principal, double annualRate, int months) {
        if (principal < 0 || annualRate < 0 || months <= 0) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        double monthlyRate = annualRate / 100.0 / 12.0;

        if (monthlyRate == 0) {
            return principal / months;
        }

        double numerator = monthlyRate * Math.pow(1 + monthlyRate, months);
        double denominator = Math.pow(1 + monthlyRate, months) - 1;

        return principal * (numerator / denominator);
    }

    /**
     * Calcule le profit ou la perte.
     */
    public double calculateProfit(double costPrice, double sellingPrice) {
        if (costPrice < 0 || sellingPrice < 0) {
            throw new IllegalArgumentException("Les prix ne peuvent pas être négatifs");
        }
        return sellingPrice - costPrice;
    }

    /**
     * Calcule le pourcentage de profit.
     */
    public double calculateProfitPercentage(double costPrice, double sellingPrice) {
        if (costPrice <= 0) {
            throw new IllegalArgumentException("Le prix d'achat doit être > 0");
        }

        double profit = sellingPrice - costPrice;
        return (profit / costPrice) * 100.0;
    }
}