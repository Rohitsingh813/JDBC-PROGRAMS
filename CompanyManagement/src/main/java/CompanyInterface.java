package com.companyapp;

public interface CompanyInterface {
    void addCompany(String name, String address, String branch);
    void modifyCompany(int id, String name, String address, String branch);
    void removeCompany(int id);
    void showCompanies();
    void searchCompany(int id);
}
