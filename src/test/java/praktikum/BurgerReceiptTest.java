package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BurgerReceiptTest {
    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }

    @Test
    void getReceipt_withoutIngredients_shouldContainBunOnly() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== Булочка ====)"));
        assertTrue(receipt.contains("Price: 200"));
        verify(mockBun, times(2)).getName();
    }

    @Test
    void getReceipt_withIngredients_shouldContainAllIngredients() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient1.getName()).thenReturn("Сыр");
        when(mockIngredient1.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient2.getName()).thenReturn("Кетчуп");
        when(mockIngredient2.getType()).thenReturn(IngredientType.SAUCE);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== Булочка ====)"));
        assertTrue(receipt.contains("= sauce Кетчуп ="));
        assertTrue(receipt.contains("= sauce Кетчуп ="));
        assertTrue(receipt.contains("Price: 200,000000"));
    }

    @Test
    void getReceipt_shouldContainBunNameTwice() {
        when(mockBun.getName()).thenReturn("Черная булка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient1.getName()).thenReturn("Сыр");
        when(mockIngredient1.getType()).thenReturn(IngredientType.FILLING);
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);

        String receipt = burger.getReceipt();

        int firstIndex = receipt.indexOf("(==== Черная булка ====)");
        int secondIndex = receipt.lastIndexOf("(==== Черная булка ====)");
        assertNotEquals(firstIndex, secondIndex);
    }

    @Test
    void getReceipt_shouldContainPriceInCorrectFormat() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient1.getPrice()).thenReturn(50.0f);
        when(mockIngredient1.getName()).thenReturn("Сыр");
        when(mockIngredient1.getType()).thenReturn(IngredientType.FILLING);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);

        String receipt = burger.getReceipt();
        System.out.println("Receipt: " + receipt);

        assertTrue(receipt.contains("Price: 250,000000"));
    }
}
