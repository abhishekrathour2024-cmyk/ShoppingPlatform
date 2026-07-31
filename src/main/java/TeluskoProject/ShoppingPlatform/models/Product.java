package TeluskoProject.ShoppingPlatform.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.springframework.aot.generate.GeneratedTypeReference;

import java.math.BigDecimal;
import java.util.Date;
import java.util.regex.Pattern;

@Entity
@Data
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String brand;
    private String category;
    private BigDecimal price;

    @Column(name = "quantity")
    private int stockQuantity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseDate;

    @Column(name = "available")
    private boolean productAvailable;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
}