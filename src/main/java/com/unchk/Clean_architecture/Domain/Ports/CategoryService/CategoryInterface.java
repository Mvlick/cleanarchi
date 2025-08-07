package com.unchk.Clean_architecture.Domain.Ports.CategoryService;

import com.unchk.Clean_architecture.Domain.Entity.Category;

import java.util.List;

public interface CategoryInterface {

    public List <Category> listCategories();
    
    public Category createCategories(Category category);
    public void deleteCategories(Long id);
    
  

}
