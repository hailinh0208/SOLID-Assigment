import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import psi.assignment.domain.model.OrderItem;
import psi.assignment.infrastructure.controller.dto.PlaceOrderRequest;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.util.Arrays;

@SpringBootTest(classes = psi.assignment.CleanArchitectureApplication.class)
@AutoConfigureMockMvc
public class OrderControllerTest {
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
