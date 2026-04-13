import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CartTest {

    @Test
    void testAddItem() {
        Cart cart = new Cart();
        cart.addItem(100);
        assertEquals(100, cart.getTotal());
    }

    @Test
    void testRemoveItem() {
        Cart cart = new Cart();
        cart.addItem(100);
        cart.removeItem(100);
        assertEquals(0, cart.getTotal());
    }

    @Test
    void testMultipleItems() {
        Cart cart = new Cart();
        cart.addItem(100);
        cart.addItem(200);
        assertEquals(300, cart.getTotal());
    }
}