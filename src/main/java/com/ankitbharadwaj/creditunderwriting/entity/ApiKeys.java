package com.ankitbharadwaj.creditunderwriting.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "API_KEYS")
public class ApiKeys {
    @Id
    @Column(name = "CLIENT_KEY")
    private String clientKey;
    @Column(name = "CLIENT_NAME")
    private String clientName;
    @Column(name = "ACTIVE")
    private boolean active;

    public ApiKeys() {
    }

    public ApiKeys(String clientKey, String clientName, boolean active) {
        this.clientKey = clientKey;
        this.clientName = clientName;
        this.active = active;
    }

    public String getClientKey() {
        return clientKey;
    }

    public void setClientKey(String clientKey) {
        this.clientKey = clientKey;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

}
