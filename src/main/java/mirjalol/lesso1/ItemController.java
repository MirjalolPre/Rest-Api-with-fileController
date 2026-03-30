package mirjalol.lesso1;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService service;


    public ItemController(ItemService service) {
        this.service = service;
    }
    @GetMapping
    public List<Item> getAll() {
        return service.getAll();
    }
    @PostMapping
    public Item create(@RequestBody Item item) {
        return service.create(item);
    }
    @GetMapping("/{id}")
    public Item getById(@PathVariable long id) {
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public Item update(@PathVariable long id, @RequestBody Item item) {
        return service.update(id, item);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
