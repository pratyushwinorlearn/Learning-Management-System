package com.example.demo.material;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterialRepository extends JpaRepository<Material, Long> {
	List<Material> findByCourseAndYear(String course, String year);

}
