package com.unchk.Clean_architecture.Infrastructure.Models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor

@Builder
public class CategoryModel extends AbstractModel{

    private  String name;
    private  String Image;
    @OneToMany(mappedBy = "category",fetch = FetchType.LAZY)
    private List<Product> products;
    
    
    
	public CategoryModel(String name, String image, List<Product> products) {
		super();
		this.name = name;
		Image = image;
		this.products = products;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getImage() {
		return Image;
	}
	public void setImage(String image) {
		Image = image;
	}
	public List<Product> getProducts() {
		return products;
	}
	public void setProducts(List<Product> products) {
		this.products = products;
	}
    
    

}
