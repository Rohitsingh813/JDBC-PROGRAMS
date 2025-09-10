package com.companyapp;

import java.sql.*;

public class CompanyOperations implements CompanyInterface {

    @Override
    public void addCompany(String name, String address, String branch) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(QueryConstants.INSERT_COMPANY)) {
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, branch);
            ps.executeUpdate();
            System.out.println("✅ Company added.");
        } catch (SQLException e) {
            System.err.println("Error adding company: " + e.getMessage());
        }
    }

    @Override
    public void modifyCompany(int id, String name, String address, String branch) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(QueryConstants.UPDATE_COMPANY)) {
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, branch);
            ps.setInt(4, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Company updated." : "❌ Company not found.");
        } catch (SQLException e) {
            System.err.println("Error updating company: " + e.getMessage());
        }
    }

    @Override
    public void removeCompany(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(QueryConstants.DELETE_COMPANY)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "✅ Company removed." : "❌ Company not found.");
        } catch (SQLException e) {
            System.err.println("Error removing company: " + e.getMessage());
        }
    }

    @Override
    public void showCompanies() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(QueryConstants.SELECT_ALL)) {

            System.out.println("ID | NAME | ADDRESS | BRANCH");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("branch"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching companies: " + e.getMessage());
        }
    }

    @Override
    public void searchCompany(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(QueryConstants.SEARCH_COMPANY)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Found: %d | %s | %s | %s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("branch"));
                } else {
                    System.out.println("❌ Company not found.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching company: " + e.getMessage());
        }
    }
}
