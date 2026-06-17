package com.perfulandia.microservicio.proveedores.service;

import com.perfulandia.microservicio.proveedores.entities.Proveedor;
import com.perfulandia.microservicio.proveedores.repositories.ProveedorRepository;
import org.springframework.stereotype.Service;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    // Inyección de dependencias mediante constructor (Buenas prácticas recomendadas)
    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public Proveedor registrarProveedor(Proveedor proveedor) {
        // Regla de Negocio 1: Validar nombre obligatorio
        if (proveedor.getNombre() == null || proveedor.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del proveedor es obligatorio.");
        }
        
        // Regla de Negocio 2: Validar formato del correo de contacto básico
        if (proveedor.getContactoEmail() == null || !proveedor.getContactoEmail().contains("@")) {
            throw new IllegalArgumentException("El correo electrónico de contacto no es válido.");
        }

        // Regla de Negocio 3: Validar marca distribuida obligatoria
        if (proveedor.getMarcaDistribuidora() == null || proveedor.getMarcaDistribuidora().trim().isEmpty()) {
            throw new IllegalArgumentException("La marca distribuidora asociada es obligatoria.");
        }

        // Si pasa todas las validaciones, lo guardamos en la base de datos
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor obtenerProveedorPorMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la marca a buscar no puede estar vacío.");
        }
        
        // Buscamos en el repositorio. Si no existe, lanzamos una excepción controlada.
        return proveedorRepository.findByMarcaDistribuidora(marca)
                .orElseThrow(() -> new IllegalArgumentException("No se encontró ningún proveedor asociado a la marca: " + marca));
    }
}