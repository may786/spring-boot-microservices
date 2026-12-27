package demo.catalog;
import org.junit.jupiter.api.Test;import org.springframework.web.server.ResponseStatusException;import static org.junit.jupiter.api.Assertions.*;
class CatalogTest{@Test void product(){assertEquals(7900,new CatalogController().one(1).cents());}@Test void unknown(){assertThrows(ResponseStatusException.class,()->new CatalogController().one(99));}}
