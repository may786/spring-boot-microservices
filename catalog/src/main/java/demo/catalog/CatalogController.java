package demo.catalog;
import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import org.springframework.http.HttpStatus;import java.util.*;
@RestController @RequestMapping("/products") public class CatalogController{
 record Product(long id,String name,long cents){}
 private final Map<Long,Product> items=Map.of(1L,new Product(1,"USB hub",7900),2L,new Product(2,"Desk lamp",12000));
 @GetMapping public Collection<Product> all(){return items.values();}
 @GetMapping("/{id}") public Product one(@PathVariable long id){var product=items.get(id);if(product==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Unknown product");return product;}
}
