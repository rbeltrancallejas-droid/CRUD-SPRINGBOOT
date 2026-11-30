package edu.tecmm.erm.crudsprinboot.services;

import edu.tecmm.erm.crudsprinboot.model.Client;
import java.util.List;

public interface ClientService {
    List<Client> getAllClients();
    Client getClientById(Long id);
    Client createClient(Client client);
    Client updateClient(Client client);
    void deleteClient(Long id);
}