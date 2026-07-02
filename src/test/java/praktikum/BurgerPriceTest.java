package praktikum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class BurgerPriceTest {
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
    void getPrice_withoutIngredients_shouldReturnDoubleBunPrice() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        float price = burger.getPrice();

        assertEquals(200.0f, price, 0.001);
        verify(mockBun, times(1)).getPrice();
    }

    @Test
    void getPrice_withIngredients_shouldSumAllPrices() {
        when(mockBun.getPrice()).thenReturn(50.0f);
        when(mockIngredient1.getPrice()).thenReturn(30.0f);
        when(mockIngredient2.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        float price = burger.getPrice();

        assertEquals(150.0f, price, 0.001);
        verify(mockBun, times(1)).getPrice();
        verify(mockIngredient1, times(1)).getPrice();
        verify(mockIngredient2, times(1)).getPrice();
    }

    @Test
    void getPrice_withManyIngredients_shouldSumAll() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockIngredient1.getPrice()).thenReturn(10.0f);
        when(mockIngredient2.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient1); // добавили ещё один

        float price = burger.getPrice();

        assertEquals(200.0f + 10.0f + 20.0f + 10.0f, price, 0.001);
    }
}
