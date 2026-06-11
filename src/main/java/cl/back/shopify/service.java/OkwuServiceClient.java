package cl.back.shopify.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;

@Service
public class OkwuServiceClient {

    private final RestClient restClient;

    public OkwuServiceClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://api.okwu.cl")
                .build();
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> extraerDatosExternos() {
        try {
            return restClient.get()
                    .uri("/v1/endpoints-datos") // Reemplazar por el endpoint real provisto
                    .retrieve()
                    .body(List.class);
        } catch (Exception e) {
            return List.of(Map.of("error", "Error de conexión con okwu.cl: " + e.getMessage()));
        }
    }
}