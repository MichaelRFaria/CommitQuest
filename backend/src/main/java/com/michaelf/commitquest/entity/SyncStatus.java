package com.michaelf.commitquest.entity;

import jakarta.persistence.*;

// database entity for a user's synchronisation status
@Entity
@Table(name = "sync_status")
public class SyncStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Boolean syncCompleted;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Hibernate no-args constructor requirement
    protected SyncStatus() {
    }

    public SyncStatus(User user) {
        this.user = user;
        this.syncCompleted = true;
    }

    public Boolean getSyncCompleted() {
        return syncCompleted;
    }

    public void setSyncCompleted(Boolean syncCompleted) {
        this.syncCompleted = syncCompleted;
    }
}
