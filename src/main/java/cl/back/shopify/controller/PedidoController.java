package cl.back.shopify.controller;

import cl.back.shopify.model.Pedido;
import cl.back.shopify.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedido>> getAllPedidos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> getPedidoById(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<?> createPedido(@RequestBody Pedido pedido) {
        // Validación manual básica para asegurar datos mínimos sin romper el compilador
        if (pedido.getProductoCodigo() == null || pedido.getProductoNombre() == null) {
            return ResponseEntity.badRequest().body("El código y nombre del producto son obligatorios");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.guardar(pedido));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePedido(@PathVariable Long id, @RequestBody Pedido pedidoActualizado) {
        if (pedidoActualizado.getProductoCodigo() == null || pedidoActualizado.getProductoNombre() == null) {
            return ResponseEntity.badRequest().body("Datos de actualización incompletos");
        }
        return ResponseEntity.ok(pedidoService.actualizar(id, pedidoActualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePedido(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}