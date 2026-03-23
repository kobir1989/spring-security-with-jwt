package com.kabir.springSecEx.repository;

import com.kabir.springSecEx.models.UsersEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends CrudRepository<UsersEntity, Long> {

    Optional<UsersEntity> findByEmail(String email);
}
