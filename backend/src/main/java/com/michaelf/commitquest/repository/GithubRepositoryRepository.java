package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubRepository;
import org.springframework.data.repository.CrudRepository;

public interface GithubRepositoryRepository extends CrudRepository<GithubRepository, Long> {
}
