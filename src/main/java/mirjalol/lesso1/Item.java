package mirjalol.lesso1;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Item {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String path;
}
