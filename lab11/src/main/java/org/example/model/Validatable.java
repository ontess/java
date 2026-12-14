package org.example.model;

import org.example.exception.InvalidTaskException;

public interface Validatable {
    void validate() throws InvalidTaskException;
}
