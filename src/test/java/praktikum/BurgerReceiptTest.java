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
    private Ingredient mockSauce;

    @Mock
    private Ingredient mockFilling;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }

    //  Для пустого бургера (только булки)

    @Test
    void getReceiptWithoutIngredientsShouldContainBunName() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== Булочка ====)"));
    }

    @Test
    void getReceiptWithoutIngredientsShouldContainCorrectPrice() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("200"));
    }

    @Test
    void getReceiptShouldCallGetNameOnBun() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        burger.getReceipt();

        // Вынесла проверку поведения мока в отдельный тест
        verify(mockBun, times(2)).getName();
    }

    //Для бургера с ингредиентами

    @Test
    void getReceiptWithIngredientsShouldContainSauce() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauce.getName()).thenReturn("Кетчуп");
        when(mockSauce.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauce.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce Кетчуп ="));
    }

    @Test
    void getReceiptWithIngredientsShouldContainFilling() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockFilling.getName()).thenReturn("Сыр");
        when(mockFilling.getType()).thenReturn(IngredientType.FILLING);
        when(mockFilling.getPrice()).thenReturn(30.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockFilling);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= filling Сыр ="));
    }

    // Логика формирования структуры чека

    @Test
    void getReceiptShouldContainBunNameTwice() {
        when(mockBun.getName()).thenReturn("Черная булка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauce.getName()).thenReturn("Кетчуп");
        when(mockSauce.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauce.getPrice()).thenReturn(50.0f);
        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);

        String receipt = burger.getReceipt();

        int firstIndex = receipt.indexOf("(==== Черная булка ====)");
        int secondIndex = receipt.lastIndexOf("(==== Черная булка ====)");

        // Одна ключевая проверка — что индексы не совпадают (значит строки две)
        assertNotEquals(firstIndex, secondIndex);
    }

    @Test
    void getReceiptShouldContainPriceInCorrectFormat() {
        when(mockBun.getName()).thenReturn("Булочка");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauce.getPrice()).thenReturn(50.0f);
        when(mockSauce.getName()).thenReturn("Сыр");
        when(mockSauce.getType()).thenReturn(IngredientType.FILLING);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("250"));
    }
}