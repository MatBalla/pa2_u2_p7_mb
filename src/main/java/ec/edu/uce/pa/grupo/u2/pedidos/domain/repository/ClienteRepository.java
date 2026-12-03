package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {
    //Create
    public void create(Cliente cliente);

    //Read por id
    public Cliente read(Integer id);

    //Update
    public void update(Cliente cliente);

    //Delete
    public void delete(Integer id);

    //JPQL
    public Optional<Cliente> readByIdentification(String cedula);
    public List<Cliente> readAll();

    //Native
    public Optional<Cliente> readyByIdentificationNative(String cedula);
    public List<Cliente> readAllIdentificationsNative();

    //Named
    public Optional<Cliente> readyByIdentificationNamed(String cedula);
    public Optional<Cliente> readyByEmailNamed(String correo);

    //NamedNative
    public Optional<Cliente> readyByIdentificationNamedNative(String cedula);
    public Optional<Cliente> readyByEmailNamedNative(String correo);

    //Criteria
    public Optional<Cliente> readByIdentificationCriteria(String cedula);

    //Dinamico
    public List<Cliente> readAllDinamic(String nombre, String correo, String cedula);

}
