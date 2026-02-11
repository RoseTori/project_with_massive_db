package com.db.db.services.impl;

import com.db.db.models.Title;
import com.db.db.models.TitleId;
import com.db.db.repositories.TitleRepository;
import com.db.db.services.interfaces.SalaryService;
import com.db.db.services.interfaces.TitleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TitleServiceImpl implements TitleService {

    private final TitleRepository titleRepository;

    @Override
    public Title save(Title title) {
        return titleRepository.save(title);
    }

    @Override
    public Optional<Title> findById (TitleId titleId) {
        return titleRepository.findById(titleId);
    }

    @Override
    public Page<Title> findAll(Pageable pageable) {
        return titleRepository.findAll(pageable);
    }

    @Override
    public boolean isExists(TitleId id) {
        return  titleRepository.existsById(id);
    }

    @Override
    public void delete(TitleId id) {
        titleRepository.deleteById(id);
    }
}
