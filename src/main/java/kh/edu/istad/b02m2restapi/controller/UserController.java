package kh.edu.istad.b02m2restapi.controller;

import kh.edu.istad.b02m2restapi.dio.UserResponse;
import kh.edu.istad.b02m2restapi.dio.UserCreateRequest;
import kh.edu.istad.b02m2restapi.dio.UserUpdateRequest;
import kh.edu.istad.b02m2restapi.service.impl.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

//UI standard
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest
            ) {
        return userService.updateById(id, userUpdateRequest);
    }

    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
        return userService.create(userCreateRequest);
    }

    @GetMapping(params = "!pageNumber")
    public List<UserResponse> getAll() {
        return userService.getAll();
    }
    @GetMapping(params = "pageNumber")
    public Page<UserResponse> getAllWithPaging (
    @RequestParam(required = false,defaultValue = "0") int pageNumber,
    @RequestParam(required = false,defaultValue = "25") int pageSize
    )
    {
        return userService.getAllWithPaging(pageNumber,pageSize);
    }


    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id){
        return userService.getById(id);
    }
    @ResponseStatus(HttpStatus.CREATED)


    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable UUID id) {
        userService.delete(id);
    }
}
