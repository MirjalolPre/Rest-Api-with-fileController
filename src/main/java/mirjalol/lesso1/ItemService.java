package mirjalol.lesso1;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ItemService {
    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }
    public Item create(Item item) {
        return repository.save(item);
    }
    public List<Item> getAll() {
        return repository.findAll();
    }

    public Item getById(Long id) {
        return repository.findById(id);
    }

    public Item update(Long id, Item item) {
        return repository.update(id, item);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}
