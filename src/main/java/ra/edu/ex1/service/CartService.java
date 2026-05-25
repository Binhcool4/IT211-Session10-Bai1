package ra.edu.ex1.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import ra.edu.ex1.model.CartItem;
import ra.edu.ex1.model.CartRequest;
import ra.edu.ex1.repository.CartItemRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartItemRepository repository;

    public CartItem addToCart(CartRequest req) {
        return repository.findByUserIdAndProductId(req.getUserId(), req.getProductId())
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + req.getQuantity());
                    CartItem saved = repository.save(existing);
                    log.info("Updated cart item for userId={}, productId={}, newQuantity={}", req.getUserId(), req.getProductId(), saved.getQuantity());
                    return saved;
                })
                .orElseGet(() -> {
                    CartItem item = CartItem.builder()
                            .userId(req.getUserId())
                            .productId(req.getProductId())
                            .quantity(req.getQuantity())
                            .build();
                    CartItem saved = repository.save(item);
                    log.info("Added new cart item userId={}, productId={}, quantity={}", saved.getUserId(), saved.getProductId(), saved.getQuantity());
                    return saved;
                });
    }

    public List<CartItem> getCartByUserId(String userId) {
        List<CartItem> list = repository.findByUserId(userId);
        log.info("Retrieved {} items for userId={}", list.size(), userId);
        return list;
    }

    public CartItem updateCartItem(Long id, CartRequest req) {
        CartItem item = repository.findById(id).orElseThrow(() -> new NoSuchElementException("CartItem not found: " + id));
        item.setUserId(req.getUserId());
        item.setProductId(req.getProductId());
        item.setQuantity(req.getQuantity());
        CartItem saved = repository.save(item);
        log.info("Updated cart item id={}, userId={}, productId={}, quantity={}", saved.getId(), saved.getUserId(), saved.getProductId(), saved.getQuantity());
        return saved;
    }

    public void deleteCartItem(Long id) {
        repository.deleteById(id);
        log.info("Deleted cart item id={}", id);
    }

}

