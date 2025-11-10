package com.tnsif.mall.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.mall.entity.Mall;
import com.tnsif.mall.service.MallService;

@RestController
@RequestMapping
public class MallController {
	
	 @Autowired
	    private MallService mallService;
	 	
	 	@GetMapping("/")
	 	public String arul() {
	 		return "Hi from Arul Raj";
	 	}
	    @PostMapping("/mallservice")
	    public Mall createMall(@RequestBody Mall mall) {
	        return mallService.saveMall(mall);
	    }

	    @GetMapping("/mallservice")
	    public List<Mall> getAllMalls() {
	        return mallService.getAllMalls();
	    }

	    @GetMapping("/{id}")
	    public Optional<Mall> getMallById(@PathVariable Long id) {
	        return mallService.getMallById(id);
	    }

	    @PutMapping("/{id}")
	    public Mall updateMall(@PathVariable Long id, @RequestBody Mall mall) {
	        mall.setId(id);
	        return mallService.saveMall(mall);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteMall(@PathVariable Long id) {
	        mallService.deleteMall(id);
	        return "Mall deleted successfully with ID: " + id;
	    }
}
