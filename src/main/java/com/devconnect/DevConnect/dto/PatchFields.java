package com.devconnect.DevConnect.dto;

import java.util.HashSet;
import java.util.Set;

/** Tracks JSON properties present in a PATCH body, including explicit nulls. */
public abstract class PatchFields {
    private final Set<String> suppliedFields = new HashSet<>();
    protected void markSupplied(String field) { suppliedFields.add(field); }
    public boolean has(String field) { return suppliedFields.contains(field); }
}
