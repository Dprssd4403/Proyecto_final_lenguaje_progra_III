package com.example.proyectoFinal.codehub.service;

import com.example.proyectoFinal.codehub.model.Client;
import com.example.proyectoFinal.codehub.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> obtenerTodosLosClientes() {
        return clientRepository.findAll();
    }

    public Client guardarCliente(Client client) {
        return clientRepository.save(client);
    }
}