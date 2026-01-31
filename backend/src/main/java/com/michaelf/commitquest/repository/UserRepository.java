package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {}
