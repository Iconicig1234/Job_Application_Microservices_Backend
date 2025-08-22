package com.project.jobApplication.company;

import java.util.List;

public interface CompanyService {
    List<Company> findAllCompanies();
    void createCompany(Company company);
    Company getCompanyById(Long id);
    boolean deleteCompanyById(Long id);
    boolean updateCompanyById(Long id, Company updatedCompany);
}
