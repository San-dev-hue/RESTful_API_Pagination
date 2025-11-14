package in.san.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import in.san.main.models.Products;
import in.san.main.service.ProductsService;

@Controller
public class ProductsController 
{
	@Autowired
	private ProductsService productsService;
	
  @GetMapping("/products")
  public String getProductsList(@RequestParam(defaultValue="1" ) int pageNo,Model model)throws Exception
  {
	  int pageSize = 5;
	  int pageIndex= pageNo-1;
	  
	  Pageable pageable = PageRequest.of(pageIndex,pageSize);
	  
//	  List<Products> productsList=productsService.getProductsService(pageable);
	  Page<Products> productsPage=productsService.getProductsService(pageable);
	  model.addAttribute("modelProductsList", productsPage.getContent());
	  model.addAttribute("modelCurrentPage", pageNo);
	  model.addAttribute("modelTotalPages", productsPage.getTotalPages());
	  return "view-all-products";
  }
}
