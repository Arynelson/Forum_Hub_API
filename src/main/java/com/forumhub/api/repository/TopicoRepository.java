package com.forumhub.api.repository;

import com.forumhub.api.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // JpaRepository já nos fornece:
    // - save()
    // - findById()
    // - findAll()
    // - deleteById()
    // - getReferenceById()
    // - e muitos outros!
}
