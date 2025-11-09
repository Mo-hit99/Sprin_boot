package com.RestFullexample.RestApis.repository;

import com.RestFullexample.RestApis.entity.Istudents;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IrepositryStudent extends JpaRepository<Istudents,Long> {
}
