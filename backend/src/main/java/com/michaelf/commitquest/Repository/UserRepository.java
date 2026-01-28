package com.michaelf.commitquest.Repository;

import com.michaelf.commitquest.Entity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {}
