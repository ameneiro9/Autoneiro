package com.tfg.coches.user.infrastructure.mapper;

import com.tfg.coches.user.domain.model.User;
import com.tfg.coches.user.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toDomain(UserEntity entity);

    UserEntity toEntity(User user);

    List<User> toDomainList(List<UserEntity> users);
}
