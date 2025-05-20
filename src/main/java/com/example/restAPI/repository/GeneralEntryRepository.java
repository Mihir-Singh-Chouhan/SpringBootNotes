package com.example.restAPI.repository;
import com.example.restAPI.entity.generalEntry;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface GeneralEntryRepository extends JpaRepository<generalEntry,Long> {
}
