package ra.edu.ex1.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartRequest {

    @NotBlank
    private String userId;

    @NotBlank
    private String productId;

    @NotNull
    @Min(1)
    private Integer quantity;

}

