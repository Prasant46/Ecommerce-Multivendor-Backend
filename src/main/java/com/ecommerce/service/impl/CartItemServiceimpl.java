package com.ecommerce.service.impl;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.User;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemServiceimpl implements CartItemService {
    private final CartItemRepository cartItemRepository;


    @Override
    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws Exception {
        CartItem item = findCartItemById(id);

        User cartItemUser = item.getCart().getUser();

        if (!cartItemUser.getId().equals(userId)) {
            throw new Exception("You can't update this cart Item");
        }
        item.setQuantity(cartItem.getQuantity());
        item.setMrpPrice((int) (item.getQuantity() * item.getProduct().getMrpPrice()));
        item.setSellingPrice((int) (item.getQuantity() * item.getProduct().getSellingPrice()));
        return cartItemRepository.save(item);
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) throws Exception {
        CartItem item = findCartItemById(cartItemId);
        User cartItemUser = item.getCart().getUser();

        if (!cartItemUser.getId().equals(userId)) {
            throw new Exception("You can't delete this cart Item");
        }
        cartItemRepository.delete(item);
    }

    @Override
    public CartItem findCartItemById(Long id) throws Exception {
        return cartItemRepository.findById(id).orElseThrow(() ->
                new Exception("Cart item not found with id: " + id)
        );
    }
}
