package com.javaspringatt.atividadebancodedados.repository;
import com.javaspringatt.atividadebancodedados.models.AttModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttRepository extends JpaRepository<AttModel, Integer> {

}
