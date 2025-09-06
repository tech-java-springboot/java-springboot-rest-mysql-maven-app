package com.codeoncewidakash.payload;

import java.io.Serializable;

public record EmployeeRequest(String firstName, String lastName, String email, Long mobile, String dept) implements Serializable {

}
