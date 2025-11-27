package br.cesul.spacecargo.utils;

/**
 * Classe utilitária com funções puras de validação.
 * Implementar estas funções para passarem nos testes parametrizados (CargoValidatorsTest).
 */
public final class CargoValidators {

    private CargoValidators() {}

    /**
     * Valida se a string não é nula e não é vazia.
     * Verifique se s != null e se s.trim() não é vazio.
     */
    public static boolean notBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }
    /**
     * Valida o destino da carga.
     * Deve ter pelo menos 3 caracteres
     */
    public static boolean validDestination(String s) {
        return s != null && s.trim().length() >= 3;
    }

    /**
     * Valida o peso da carga.
     * Deve ser entre 0.1 e 1000.0 (inclusive).
     */
    public static boolean validWeight(double value) {
        return validWeight(value, 0.1, 1000.0);
    }

    /**
     * Valida o peso da carga com limites customizados.
     */
    public static boolean validWeight(double value, double min, double max) {
        return value >= min && value <= max;
    }
}