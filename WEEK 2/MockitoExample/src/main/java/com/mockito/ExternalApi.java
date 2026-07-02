package com.mockito;

// This represents an external API that our service depends on.
// In real life this might call a remote server, database, etc.
public interface ExternalApi {
    String getData();
}