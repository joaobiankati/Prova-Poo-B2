package br.cesul.spacecargo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

//Classe pronta, nao precisa mexer
class CargoTest {

    @Test
    @DisplayName("Construtor padrão inicia ID, strings vazias e fragile=false")
    void defaultConstructor_initializesFields() {
        // ACT
        CargoModel c = new CargoModel();

        // ASSERT
        assertNotNull(c.getId(), "ID deve ser gerado automaticamente (UUID)");
        assertEquals("", c.getDescription(), "Descrição deve iniciar vazia para evitar NPE");
        assertEquals("", c.getDestination(), "Destino deve iniciar vazio");
        assertEquals(0.0, c.getWeight(), 0.0001);
        assertFalse(c.isFragile(), "Carga deve nascer como NÃO frágil por padrão");
    }

    @Test
    @DisplayName("Construtor completo preenche campos mantendo ID gerado")
    void fullConstructor_setsFields() {
        // ARRANGE
        String desc = "Suprimentos";
        String dest = "Marte";
        double weight = 500.0;
        boolean fragile = true;

        // ACT
        CargoModel c = new CargoModel(desc, dest, weight, fragile);

        // ASSERT
        assertNotNull(c.getId(), "ID deve existir");
        assertEquals(desc, c.getDescription());
        assertEquals(dest, c.getDestination());
        assertEquals(weight, c.getWeight(), 0.0001);
        assertTrue(c.isFragile(), "Deve refletir o valor passado no construtor");
    }
}