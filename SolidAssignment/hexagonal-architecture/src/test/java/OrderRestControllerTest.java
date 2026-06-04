import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import psi.assignment.adapters.driving.dto.PlaceOrderRequest;
import psi.assignment.core.domain.model.OrderItem;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = psi.assignment.HexagonalArchitectureApplication.class)
@AutoConfigureMockMvc
public class OrderRestControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testControllerFlow_Success() throws Exception {
        PlaceOrderRequest request = new PlaceOrderRequest();
        request.setCustomerId(1001L);
        request.setItems(Arrays.asList(
                new OrderItem("Bàn phím cơ", 120.0, 1),
                new OrderItem("Chuột không dây", 40.0, 2)
        ));

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.orderId").exists())
                .andExpect(jsonPath("$.total").value(200.0));
    }
}
