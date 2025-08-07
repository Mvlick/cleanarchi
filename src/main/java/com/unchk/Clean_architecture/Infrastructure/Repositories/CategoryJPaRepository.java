package com.unchk.Clean_architecture.Infrastructure.Repositories;

import com.unchk.Clean_architecture.Infrastructure.Models.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryJPaRepository extends JpaRepository<CategoryModel, Long> {

}
