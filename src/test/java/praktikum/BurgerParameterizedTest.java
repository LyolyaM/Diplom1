package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class BurgerParameterizedTest {
    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }

    @ParameterizedTest
    @CsvSource({
            "100.0, 50.0, 250.0",
            "80.0, 20.0, 180.0",
            "150.0, 75.0, 375.0",
            "0.0, 10.0, 10.0",
            "200.0, 0.0, 400.0"
    })
    void getPrice_withDifferentPrices_shouldReturnCorrectSum(float bunPrice, float ingredientPrice, float expected) {
        when(mockBun.getPrice()).thenReturn(bunPrice);
        when(mockIngredient.getPrice()).thenReturn(ingredientPrice);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        float price = burger.getPrice();

        assertEquals(expected, price, 0.001);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5, 10})
    void getPrice_withDifferentIngredientCount_shouldCalculateCorrectly(int ingredientCount) {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient.getPrice()).thenReturn(50.0f);

        burger.setBuns(mockBun);
        for (int i = 0; i < ingredientCount; i++) {
            burger.addIngredient(mockIngredient);
        }

        float expected = 200.0f + 50.0f * ingredientCount;
        float actual = burger.getPrice();

        assertEquals(expected, actual, 0.001);
    }
}
