package com.codeoncewidakash.payload;

import java.io.Serializable;

public record EmployeeResponse(Long id, String firstName, String lastName, String email, Long mobile, String dept) implements Serializable {

}
