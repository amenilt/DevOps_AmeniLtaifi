package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires du service Entreprise (sans base de données : le repository est simulé avec Mockito).
 */
@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise_doitSauvegarderEtRetournerLEntreprise() {
        Entreprise entreprise = Entreprise.builder().nom("ESPRIT").adresse("Tunis").build();
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = entrepriseService.addEntreprise(entreprise);

        assertNotNull(resultat);
        assertEquals("ESPRIT", resultat.getNom());
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void getEntrepriseById_doitRetournerNullSiInexistante() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        Entreprise resultat = entrepriseService.getEntrepriseById(99L);

        assertNull(resultat);
        verify(entrepriseRepository).findById(99L);
    }
}
