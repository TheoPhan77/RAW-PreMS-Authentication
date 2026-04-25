package com.projetsante.authentication.services;

import com.projetsante.authentication.dao.repositories.CompteUtilisateurRepository;
import com.projetsante.authentication.entities.CompteUtilisateur;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@Slf4j
@RequiredArgsConstructor
public class ExtendedUserDetailsService implements UserDetailsService {

    private final CompteUtilisateurRepository compteRepository;

    @Override
    public UserDetails loadUserByUsername(String identifiant) throws UsernameNotFoundException {
        return compteRepository.findByIdentifiant(identifiant)
                .map(this::toUserDetails)
                .orElseThrow(() -> new UsernameNotFoundException("Compte introuvable : " + identifiant));
    }

    private UserDetails toUserDetails(CompteUtilisateur compte) {
        return new User(
                compte.getIdentifiant(),
                compte.getMotDePasseHash(),
                Collections.singleton(new SimpleGrantedAuthority(compte.getRole()))
        );
    }
}
