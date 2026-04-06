package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.SyncStatus;
import com.michaelf.commitquest.entity.User;
import org.springframework.data.repository.CrudRepository;

public interface SyncStatusRepository extends CrudRepository<SyncStatus, Long> {

    SyncStatus findByUser(User user);
}
