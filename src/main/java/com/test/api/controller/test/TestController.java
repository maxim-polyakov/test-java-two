package com.test.api.controller.test;

import com.test.model.Test;
import com.test.service.TestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller to handle requests to create, update and view orders.
 */
@RestController
@RequestMapping("/test")
@Tag(name = "Test", description = "Test")
public class TestController {

    @Autowired
    private TestService testService;

    @GetMapping
    @Operation(
        summary = "Test",
        description = "Test"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Test",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(schema = @Schema(implementation = Test.class))
            )
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Пользователь не аутентифицирован"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Недостаточно прав для просмотра заказов"
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера"
        )
    })
    public List<Test> getTest(){

        return testService.getTests();
    }

    @PostMapping
    @Operation(
        summary = "Test",
        description = "Test"
    )
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Заказ успешно создан",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Test.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Некорректные данные заказа"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Пользователь не аутентифицирован"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Недостаточно прав для создания заказа"
        ),
        @ApiResponse(
            responseCode = "422",
            description = "Невозможно создать заказ (например, товара нет в наличии)"
        ),
        @ApiResponse(
            responseCode = "500",
            description = "Внутренняя ошибка сервера"
        )
    })
    public Test createTest(
        @Parameter(hidden = true)

        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Test",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Test.class)
            )
        )
        @Valid @RequestBody Test test) {


        return testService.createTest(test);
    }
}