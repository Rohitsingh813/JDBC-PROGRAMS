package com.companyapp;

public class QueryConstants {
    public static final String INSERT_COMPANY =
            "INSERT INTO company (name, address, branch) VALUES (?, ?, ?)";
    public static final String UPDATE_COMPANY =
            "UPDATE company SET name=?, address=?, branch=? WHERE id=?";
    public static final String DELETE_COMPANY =
            "DELETE FROM company WHERE id=?";
    public static final String SELECT_ALL =
            "SELECT id, name, address, branch FROM company ORDER BY id";
    public static final String SEARCH_COMPANY =
            "SELECT id, name, address, branch FROM company WHERE id=?";
}
