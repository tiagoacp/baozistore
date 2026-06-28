package com.baozistore.controller;
import com.baozistore.model.Pedido;
import com.baozistore.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository repository;
    public PedidoController(PedidoRepository repository){this.repository=repository;}

    @PostMapping
    public Pedido salvar(@RequestBody Pedido p){ return repository.save(p); }

    @GetMapping
    public List<Pedido> listar(){ return repository.findAll(); }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id){ return repository.findById(id).orElse(null); }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){ repository.deleteById(id); }
}
