package demo.orders;
import org.springframework.web.bind.annotation.*;import org.springframework.web.client.*;import org.springframework.web.server.ResponseStatusException;import org.springframework.http.HttpStatus;import org.springframework.beans.factory.annotation.Value;import org.springframework.http.client.SimpleClientHttpRequestFactory;import java.util.*;import java.util.concurrent.ConcurrentHashMap;
@RestController @RequestMapping("/orders") public class OrderController{
 record Product(long id,String name,long cents){} record Request(long productId,int quantity){} record Order(UUID id,long productId,int quantity,long totalCents){}
 private final RestClient client;private final Map<UUID,Order> orders=new ConcurrentHashMap<>();
 public OrderController(RestClient.Builder builder,@Value("${catalog.url:http://localhost:8081}") String url){var factory=new SimpleClientHttpRequestFactory();factory.setConnectTimeout(2000);factory.setReadTimeout(2000);client=builder.baseUrl(url).requestFactory(factory).build();}
 static long total(long cents,int quantity){if(quantity<1||quantity>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantity must be 1–100");return Math.multiplyExact(cents,quantity);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Order create(@RequestBody Request req){total(0,req.quantity());try{var p=client.get().uri("/products/{id}",req.productId()).retrieve().body(Product.class);if(p==null)throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Empty catalog response");var order=new Order(UUID.randomUUID(),p.id(),req.quantity(),total(p.cents(),req.quantity()));orders.put(order.id(),order);return order;}catch(HttpClientErrorException.NotFound e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unknown product");}catch(RestClientException e){throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Catalog unavailable");}}
 @GetMapping public Collection<Order> all(){return orders.values();}
}
