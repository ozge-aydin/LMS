package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateBrandsRequest;
import com.task.lms.model.dto.UpdateBrandsRequest;
import com.task.lms.model.entity.Brands;
import com.task.lms.service.impl.BrandsService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/brands")
@Tag(name = "Brands", description = "Marka işlemleri")
public class BrandsController {

    private final BrandsService brandsService;

    public BrandsController(BrandsService brandsService) {
        this.brandsService = brandsService;
    }

    @Operation(summary = "Tüm markaları getir", description = "Sistemdeki tüm markaları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(brandsService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Markayı ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Brands> findById(@PathVariable UUID id) {
        return new ResponseEntity(brandsService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Markayı kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateBrandsRequest createBrandsRequest) {
        return new ResponseEntity(brandsService.createBrand(createBrandsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Markayı güncelle")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity update( @PathVariable UUID id, @RequestBody UpdateBrandsRequest updateBrandsRequest) {
        return new ResponseEntity(brandsService.updateBrand(id,updateBrandsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Markayı ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        brandsService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/index")
    public String index() {
        return "merhabaaaaaa";
    }

}
