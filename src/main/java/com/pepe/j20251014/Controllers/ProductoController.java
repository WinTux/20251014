package com.pepe.j20251014.Controllers;

import com.pepe.j20251014.Models.Producto;
import com.pepe.j20251014.Repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    //private List<Producto> productos = new ArrayList<>();
    @Autowired
    private ProductoRepository prodRepo;
    private AtomicLong idCounter = new AtomicLong(1);

    // Listar todos los productos
    @GetMapping
    public List<Producto> getAllProductos() {
        return prodRepo.findAll();
    }

    // Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable Long id) {
        return prodRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
        /*
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

         */
    }

    // Crear un nuevo producto
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        return prodRepo.save(producto);
        /*producto.setId(idCounter.getAndIncrement());
        productos.add(producto);
        return producto;

         */
    }

    // Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable Long id, @RequestBody Producto productoDetails) {
        return prodRepo.findById(id)
                .map(producto -> {
                    producto.setNombre(productoDetails.getNombre());
                    producto.setDescripcion(productoDetails.getDescripcion());
                    producto.setPrecio(productoDetails.getPrecio());
                    producto.setCantidad(productoDetails.getCantidad());
                    // Guardamos el producto actualizado en la base de datos
                    Producto updatedProducto = prodRepo.save(producto);
                    return ResponseEntity.ok(updatedProducto);
                })
                .orElse(ResponseEntity.notFound().build());
        /*for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId().equals(id)) {
                Producto producto = productos.get(i);
                producto.setNombre(productoDetails.getNombre());
                producto.setDescripcion(productoDetails.getDescripcion());
                producto.setPrecio(productoDetails.getPrecio());
                producto.setCantidad(productoDetails.getCantidad());
                return ResponseEntity.ok(producto);
            }
        }
        return ResponseEntity.notFound().build();

         */
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteProducto(@PathVariable Long id) {
        return prodRepo.findById(id)
                .map(producto -> {
                    prodRepo.delete(producto);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
        /*boolean removed = productos.removeIf(p -> p.getId().equals(id));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();

         */
    }
}
