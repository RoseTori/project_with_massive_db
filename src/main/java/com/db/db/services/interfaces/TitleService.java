package com.db.db.services.interfaces;

import com.db.db.models.Title;
import com.db.db.models.TitleId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TitleService {

    Title save(Title title);

    Optional<Title> findById(TitleId id);

    Page<Title> findAll(Pageable pageable);

    boolean isExists(TitleId id);

    void delete(TitleId id);
}
