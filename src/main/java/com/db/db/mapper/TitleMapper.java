package com.db.db.mapper;

import com.db.db.dtos.requests.TitleRequestDTO;
import com.db.db.dtos.requests.TitleUpdateDTO;
import com.db.db.dtos.responses.TitleResponseDTO;
import com.db.db.models.Title;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring")
public interface TitleMapper {

    Title toEntity(TitleRequestDTO dto);

    Title toEntity(TitleUpdateDTO dto);

    void updateEntity(TitleUpdateDTO dto, @MappingTarget Title entity);

    TitleResponseDTO toResponse(Title entity);
}
