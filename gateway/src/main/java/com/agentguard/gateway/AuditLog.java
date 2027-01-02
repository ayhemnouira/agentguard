package com.agentguard.gateway;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

// One object of this class = one row in the audit table.
@Entity
@Table(name = "audit_log")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // PostgreSQL chooses the id
    private Long id;

    private Instant createdAt; // the created_at column

    private String agentId;

    private String httpMethod;

    private String path;

    private int status;

    // Hibernate needs an empty constructor to read rows.
    protected AuditLog() {
    }

    public AuditLog(String agentId, String httpMethod, String path, int status) {
        this.createdAt = Instant.now();
        this.httpMethod = httpMethod;
        this.path = path;
        this.agentId = agentId;
        this.status = status;
    }

    // No setters on purpose: nobody should change an audit row after it is created.
}
