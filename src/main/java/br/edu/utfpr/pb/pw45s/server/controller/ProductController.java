package br.edu.utfpr.pb.pw45s.server.controller;

import br.edu.utfpr.pb.pw45s.server.dto.ProductDto;
import br.edu.utfpr.pb.pw45s.server.model.Product;
import br.edu.utfpr.pb.pw45s.server.model.User;
import br.edu.utfpr.pb.pw45s.server.security.BellLaPadulaPolicy;
import br.edu.utfpr.pb.pw45s.server.service.AuditService;
import br.edu.utfpr.pb.pw45s.server.service.CrudService;
import br.edu.utfpr.pb.pw45s.server.service.ProductService;
import br.edu.utfpr.pb.pw45s.server.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("products")
public class ProductController extends CrudController<Product, ProductDto, Long> {

    private final ProductService productService;
    private final ModelMapper modelMapper;
    private final AuditService auditService;
    private final BellLaPadulaPolicy bellLaPadulaPolicy;
    private final UserService userService;

    public ProductController(ProductService productService,
                             ModelMapper modelMapper,
                             AuditService auditService,
                             BellLaPadulaPolicy bellLaPadulaPolicy,
                             UserService userService) {
        super(Product.class, ProductDto.class);
        this.productService = productService;
        this.modelMapper = modelMapper;
        this.auditService = auditService;
        this.bellLaPadulaPolicy = bellLaPadulaPolicy;
        this.userService = userService;
    }

    @Override
    protected CrudService<Product, Long> getService() {
        return this.productService;
    }

    @Override
    protected ModelMapper getModelMapper() {
        return this.modelMapper;
    }

    private User getLoggedUser() {
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userService.findByUsername(username);
    }

    @Override
    @GetMapping("{id}")
    public ResponseEntity<ProductDto> findOne(@PathVariable Long id) {
        User user = getLoggedUser();
        Product product = productService.findOne(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        if (!bellLaPadulaPolicy.canRead(user, product)) {
            auditService.log(user.getId(), "READ_DENIED", product.getId());
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        auditService.log(user.getId(), "READ", product.getId());
        return ResponseEntity.ok(modelMapper.map(product, ProductDto.class));
    }

    @Override
    @PostMapping
    public ResponseEntity<ProductDto> create(@RequestBody @Valid ProductDto dto) {
        User user = getLoggedUser();
        Product product = modelMapper.map(dto, Product.class);

        if (!bellLaPadulaPolicy.canWrite(user, product)) {
            auditService.log(user.getId(), "WRITE_DENIED", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Product saved = productService.save(product);
        auditService.log(user.getId(), "WRITE", saved.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(modelMapper.map(saved, ProductDto.class));
    }

}
