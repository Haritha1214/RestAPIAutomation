package Automation.Payloads;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO class for Order payload
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderPayload {
    
    @JsonProperty("id")
    private int id;
    
    @JsonProperty("petId")
    private int petId;
    
    @JsonProperty("quantity")
    private int quantity;
    
    @JsonProperty("shipDate")
    private String shipDate;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("complete")
    private boolean complete;
}

