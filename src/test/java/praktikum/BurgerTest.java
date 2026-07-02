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
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }
    // ==================== setBuns ====================
    @Test
    void setBuns_shouldSetBun() {
        burger.setBuns(mockBun);
        assertNotNull(burger.bun);
        assertEquals(mockBun, burger.bun);
    }

    // ==================== addIngredient ====================
    @Test
    void addIngredient_shouldAddToList() {
        int sizeBefore = burger.ingredients.size();
        burger.addIngredient(mockIngredient1);
        assertEquals(sizeBefore + 1, burger.ingredients.size());
        assertTrue(burger.ingredients.contains(mockIngredient1));
    }

    // ==================== removeIngredient ====================
    @Test
    void removeIngredient_shouldRemoveByIndex() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertFalse(burger.ingredients.contains(mockIngredient1));
        assertTrue(burger.ingredients.contains(mockIngredient2));
    }

    @Test
    void removeIngredient_withInvalidIndex_shouldNotThrowException() {
        burger.addIngredient(mockIngredient1);
        assertThrows(IndexOutOfBoundsException.class,
                () -> burger.removeIngredient(999));
    }

    // ==================== moveIngredient ====================
    @Test
    void moveIngredient_shouldMoveToNewPosition() {
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.moveIngredient(0, 1);
        assertEquals(mockIngredient2, burger.ingredients.get(0));
        assertEquals(mockIngredient1, burger.ingredients.get(1));
    }
}

