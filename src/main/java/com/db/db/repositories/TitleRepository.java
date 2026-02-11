package com.db.db.repositories;

import com.db.db.models.Title;
import com.db.db.models.TitleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TitleRepository extends JpaRepository<Title, TitleId> {
}
