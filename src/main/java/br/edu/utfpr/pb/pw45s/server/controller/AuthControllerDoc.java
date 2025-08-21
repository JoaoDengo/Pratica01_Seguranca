package br.edu.utfpr.pb.pw45s.server.controller;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Authentication")
@RestController
public class AuthControllerDoc {

    @PostMapping("/login")
    public void login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Login credential",
                    required = true,
                    content = @Content(
                            schema = @Schema(
                                    example = "{ \"username\": \"admin\", \"password\": \"123\" }"
                            )
                    )
            )
            @RequestBody(required = true) Object body
    ) {
        throw new IllegalStateException("This method is only for swagger documentation.");
    }
}
