package demo.orders;
import org.junit.jupiter.api.Test;import org.springframework.web.server.ResponseStatusException;import static org.junit.jupiter.api.Assertions.*;
class OrderTest{@Test void totals(){assertEquals(23700,OrderController.total(7900,3));}@Test void invalid(){assertThrows(ResponseStatusException.class,()->OrderController.total(7900,0));}}
