package mirjalol.lesso1;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ItemRepository {
    private final Map<Long,Item> db = new HashMap<>();
    private final AtomicLong counter = new AtomicLong();

    public Item save(Item item) {
        item.setId(counter.getAndIncrement());
        db.put(item.getId(), item);
        return item;
    }
    public List<Item> findAll() {
        return new ArrayList<>(db.values());
    }

    public Item findById(Long id) {
        return db.get(id);
    }
    public void delete(Long id) {
        db.remove(id);
    }
    public Item update(Long id, Item item) {
        item.setId(id);
        db.put(id, item);
        return item;
    }
     /*  public Optional<Item> findById(Integer id) {
       return db.values().stream()
               .filter(item ->item.getId().equals(id))
               .findFirst();
    }*/
}
