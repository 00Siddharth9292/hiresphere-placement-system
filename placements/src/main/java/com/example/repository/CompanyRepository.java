// Source code is decompiled from a .class file using FernFlower decompiler.
package com.example.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Company;

@Repository
public interface CompanyRepository extends CrudRepository<Company, Integer> {
}
