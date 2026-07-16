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
    private Ingredient mockSauce;

    @Mock
    private Ingredient mockFilling;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
    }

    // Проверки возвращаемого значения (assertEquals)

    @Test
    void getPriceWithoutIngredientsShouldReturnDoubleBunPrice() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        float price = burger.getPrice();

        assertEquals(200.0f, price, 0.001);
    }

    @Test
    void getPriceWithIngredientsShouldSumAllPrices() {
        when(mockBun.getPrice()).thenReturn(50.0f);
        when(mockSauce.getPrice()).thenReturn(30.0f);
        when(mockFilling.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        float price = burger.getPrice();

        assertEquals(150.0f, price, 0.001);
    }

    @Test
    void getPriceWithManyIngredientsShouldSumAll() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauce.getPrice()).thenReturn(10.0f);
        when(mockFilling.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.addIngredient(mockSauce);

        float price = burger.getPrice();

        assertEquals(240.0f, price, 0.001);
    }

    //  Проверки поведения и вызовов методов (verify)

    @Test
    void getPriceShouldCallGetPriceOnBun() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        burger.setBuns(mockBun);

        burger.getPrice();

        verify(mockBun, times(1)).getPrice();
    }

    @Test
    void getPriceShouldCallGetPriceOnIngredients() {
        when(mockBun.getPrice()).thenReturn(50.0f);
        when(mockSauce.getPrice()).thenReturn(30.0f);
        when(mockFilling.getPrice()).thenReturn(20.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        burger.getPrice();

        verify(mockSauce, times(1)).getPrice();
        verify(mockFilling, times(1)).getPrice();
    }
}
