package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        for (CartItem cartItem : shoppingCartRepository.findByUserId(userId))
        {
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(cartItem.getProduct());
            item.setQuantity(cartItem.getQuantity());

            cart.add(item);
        }

        return cart;
    }

    public void addProduct(int userId, int productId)
    {
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        if (item == null)
        {
            item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);
        }
        else
        {
            item.setQuantity(item.getQuantity() + 1);
        }

        shoppingCartRepository.save(item);
    }

    @Transactional
    public void clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);
    }
}