package cl.back.shopify.service;

import cl.back.shopify.model.Pedido;
import cl.back.shopify.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final OkwuServiceClient okwuServiceClient;

    public List<Pedido> listarTodos() {
        // Llama a la API externa para extraer endpoints u auditar datos si se requiere
        okwuServiceClient.extraerDatosExternos();
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
    }

    public Pedido guardar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Pedido actualizar(Long id, Pedido pedidoActualizado) {
        Pedido pedidoExistente = buscarPorId(id);
        
        pedidoExistente.setProductoCodigo(pedidoActualizado.getProductoCodigo());
        pedidoExistente.setProductoNombre(pedidoActualizado.getProductoNombre());
        pedidoExistente.setCantidad(pedidoActualizado.getCantidad());
        pedidoExistente.setPrecio(pedidoActualizado.getPrecio());
        pedidoExistente.setEstado(pedidoActualizado.getEstado());
        
        return pedidoRepository.save(pedidoExistente);
    }

    public void eliminar(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}