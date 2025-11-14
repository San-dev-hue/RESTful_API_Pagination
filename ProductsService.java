package in.san.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;	
import com.fasterxml.jackson.databind.ObjectMapper;

import in.san.main.models.Products;

@Service
public class ProductsService 
{
  public Page<Products> getProductsService(Pageable pageable) throws Exception
  {
	  String url="https://fakestoreapi.com/products";
	  RestTemplate resttemplate = new RestTemplate();
	  String jsonStr= resttemplate.getForObject(url, String.class);
	  
	  ObjectMapper objectMapper = new ObjectMapper();
	  JsonFactory jsonfactory=objectMapper.getFactory();
	  JsonParser jsonparser=jsonfactory.createParser(jsonStr);
	  
	  List<Products> productlist = new ArrayList<>();      
	  
	  while(jsonparser.nextToken() != null)
	  {
		  if(jsonparser.currentToken() == JsonToken.START_OBJECT)
		  {
			  Products products=objectMapper.readValue(jsonparser, Products.class);
			  productlist.add(products);
		  }
			  
	  }
	  
	  int startIndex = (int)pageable.getOffset();
	  int endIndex = Math.min((startIndex + pageable.getPageSize()),productlist.size());
	  
	  List<Products> paginatedList=productlist.subList(startIndex, endIndex);
	  return new PageImpl(paginatedList,pageable,productlist.size()) ;
  }

}
