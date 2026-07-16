package praktikum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class BurgerTest {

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

    // Для setBuns

    @Test
    void setBunsShouldSetCorrectBun() {
        burger.setBuns(mockBun);

        // Если они равны, то булка автоматически не null
        assertEquals(mockBun, burger.bun);
    }

    // Тесты для addIngredient

    @Test
    void addIngredientShouldIncreaseListSize() {
        burger.addIngredient(mockSauce);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    void addIngredientShouldPutIngredientIntoList() {
        burger.addIngredient(mockSauce);

        assertTrue(burger.ingredients.contains(mockSauce));
    }

    // Тесты для removeIngredient

    @Test
    void removeIngredientShouldDecreaseListSize() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    void removeIngredientShouldDeleteTargetIngredient() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        burger.removeIngredient(0);

        assertFalse(burger.ingredients.contains(mockSauce));
    }

    @Test
    void removeIngredientWithInvalidIndexShouldThrowException() {
        burger.addIngredient(mockSauce);

        assertThrows(IndexOutOfBoundsException.class, () -> burger.removeIngredient(999));
    }

    // Тесты для moveIngredient

    @Test
    void moveIngredientShouldPutMovedIngredientToNewIndex() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        burger.moveIngredient(0, 1);

        assertEquals(mockSauce, burger.ingredients.get(1));
    }

    @Test
    void moveIngredientShouldShiftOtherIngredients() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        burger.moveIngredient(0, 1);

        assertEquals(mockFilling, burger.ingredients.get(0));
    }
}
