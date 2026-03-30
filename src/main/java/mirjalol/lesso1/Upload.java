package mirjalol.lesso1;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Upload{
    private String originalName;
    private String generatedName;
    private long size;
    private String mimeType;
    private String uploadedPath;

}
