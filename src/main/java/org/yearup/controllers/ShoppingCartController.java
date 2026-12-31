package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.ShoppingCart;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        return shoppingCartService.getByUserId(user.getId());
    }

    @PostMapping("/products/{productId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingCart addProduct(@PathVariable int productId, Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        shoppingCartService.addProduct(user.getId(), productId);

        return shoppingCartService.getByUserId(user.getId());
    }

    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        shoppingCartService.clearCart(user.getId());

        return shoppingCartService.getByUserId(user.getId());
    }
}
