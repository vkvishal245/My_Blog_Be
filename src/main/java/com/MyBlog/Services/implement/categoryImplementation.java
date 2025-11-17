package com.MyBlog.Services.implement;

import com.MyBlog.Entity.Categories;
import com.MyBlog.Exceptions.ResourceNotFoundException;
import com.MyBlog.Repositories.CategoryRepositroy;
import com.MyBlog.Services.CategoryService;
import com.MyBlog.payload.CategoryDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class categoryImplementation implements CategoryService {

    @Autowired
    private CategoryRepositroy catRepo ;
    @Autowired
    private ModelMapper mp;

    public CategoryDto createCategory(CategoryDto cat){
      Categories cat1 = this.mp.map(cat, Categories.class);
      Categories createdcat = catRepo.save(cat1);
      return this.mp.map(createdcat, CategoryDto.class);
    }

    //update
   public CategoryDto updateCategory(CategoryDto catDto, Integer catid){

        Categories cat1 = this.catRepo.findById(catid)
                .orElseThrow(()->new ResourceNotFoundException("Categories","id",catid));
        cat1.setCategories_Description(catDto.getCategories_Description());
        cat1.setCategoriestitle(catDto.getCategoriestitle());

       Categories updatecat =  this.catRepo.save(cat1);

        return mp.map(updatecat, CategoryDto.class);


   }

    //get single
   public CategoryDto getCategory(Integer catid){
       Categories cat1 = this.catRepo.findById(catid)
               .orElseThrow(()->new ResourceNotFoundException("Categories","id",catid));
       return this.mp.map(cat1, CategoryDto.class);
   }
    //get all
   public List<CategoryDto> getAll(){
        List<Categories> cat1  = this.catRepo.findAll();
       List<CategoryDto>temp =  cat1.stream().map((cate)->this.mp.map(cate, CategoryDto.class)).collect(Collectors.toList());
    return temp;
   }

    // delete
  public boolean deleteCategory(Integer catid){
        Categories cat1 = this.catRepo.findById(catid).orElseThrow(()-> new ResourceNotFoundException("Categories" , "Id" , catid));
        this.catRepo.delete(cat1);
        return  true;
  }
}
