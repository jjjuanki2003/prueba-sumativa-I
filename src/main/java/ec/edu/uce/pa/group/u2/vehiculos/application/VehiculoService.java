package ec.edu.uce.pa.group.u2.vehiculos.application;

import java.util.List;

import ec.edu.uce.pa.group.u2.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.group.u2.vehiculos.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.group.u2.vehiculos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public Vehiculo consultar(Integer id) {
        return vehiculoRepository.consultar(id);

    }

    @Auditar
    public void insertar(Vehiculo vehiculo) {
        vehiculoRepository.insertar(vehiculo);
    }


    @Auditar
    public void actualizar(Vehiculo vehiculo) {
        vehiculoRepository.actualizar(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id) {
        vehiculoRepository.eliminar(id);
    }

    @Auditar
    public Vehiculo buscarPorPlaca(String placa) {
        return vehiculoRepository.buscarPorPlaca(placa);
    }

    @Auditar
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        return vehiculoRepository.buscarPorPrecio(precio);
    }

    @Auditar
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMaximo) {
        return vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMaximo);
    }

}
