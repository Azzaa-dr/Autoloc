package esprit.tn.tpautoloc.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import esprit.tn.tpautoloc.domain.Client;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IClientRepository;
import esprit.tn.tpautoloc.service.IClientService;
import esprit.tn.tpautoloc.web.dto.ClientDTO;
import esprit.tn.tpautoloc.web.mapper.ClientMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientDTO create(ClientDTO clientDTO) {
        // Refuser un client dont un attribut d'identification (ex. nom, e-mail) est vide.
        if (clientDTO.getIdClient() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau client ne doit pas avoir d'identifiant");
        }
        if (clientDTO.getNom() == null || clientDTO.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom du client est obligatoire");
        }
        if (clientDTO.getEmail() == null || clientDTO.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "L'email du client est obligatoire");
        }
        Client client = clientMapper.toEntity(clientDTO);
        Client savedClient = clientRepository.save(client);
        return clientMapper.toDTO(savedClient);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
        return clientMapper.toDTO(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> findAll() {
        List<Client> clients = clientRepository.findAll();
        return clientMapper.toDTOList(clients);
    }

    @Override
    public ClientDTO update(Long id, ClientDTO clientDTO) {
        Client existant = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
        if (clientDTO.getNom() != null && !clientDTO.getNom().trim().isEmpty()) {
            existant.setNom(clientDTO.getNom());
        }
        if (clientDTO.getPrenom() != null && !clientDTO.getPrenom().trim().isEmpty()) {
            existant.setPrenom(clientDTO.getPrenom());
        }
        if (clientDTO.getEmail() != null && !clientDTO.getEmail().trim().isEmpty()) {
            existant.setEmail(clientDTO.getEmail());
        }
        if (clientDTO.getNumTelephone() != null) {
            existant.setNumTelephone(clientDTO.getNumTelephone());
        }
        if (clientDTO.getNumPermis() != null) {
            existant.setNumPermis(clientDTO.getNumPermis());
        }
        if (clientDTO.getAdresse() != null) {
            existant.setAdresse(clientDTO.getAdresse());
        }
        Client updatedClient = clientRepository.save(existant);
        return clientMapper.toDTO(updatedClient);
    }

    @Override
    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client", id);
        }
        clientRepository.deleteById(id);
    }

    // ====== RECHERCHE 2.1 : Méthodes pour les requêtes avancées ======

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientDTO> findByEmail(String email) {
        return clientRepository.findByEmail(email)
                .map(clientMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientDTO> findByNumPermis(String numPermis) {
        return clientRepository.findByNumPermis(numPermis)
                .map(clientMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientDTO> findByNomContaining(String nom) {
        List<Client> clients = clientRepository.findByNomContaining(nom);
        return clients.stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return clientRepository.existsByEmail(email);
    }
}
