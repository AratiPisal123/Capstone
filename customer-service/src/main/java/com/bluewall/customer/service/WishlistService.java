package com.bluewall.customer.service;

import java.util.List;
import java.util.stream.Collectors;

import com.bluewall.customer.dto.WishlistDTO;
import com.bluewall.customer.dto.WishlistItemDTO;
import com.bluewall.customer.entity.Wishlist;
import com.bluewall.customer.entity.WishlistItem;
import com.bluewall.customer.exception.BusinessException;
import com.bluewall.customer.repository.WishlistItemRepository;
import com.bluewall.customer.repository.WishlistRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class WishlistService {

    @Inject
    WishlistRepository wishlistRepository;

    @Inject
    WishlistItemRepository wishlistItemRepository;

    public List<WishlistDTO> getUserWishlists(String userId) {
        return wishlistRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void addProductToWishlist(String userId, String wishlistId, String productId) {
        Wishlist wishlist = wishlistRepository.findByIdOptional(wishlistId)
                .orElseThrow(() -> new BusinessException("Wishlist not found"));

        if (!wishlist.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        if (wishlistItemRepository.existsInWishlist(wishlistId, productId)) {
            throw new BusinessException("Product already in wishlist");
        }

        WishlistItem item = new WishlistItem();
        item.setWishlist(wishlist);
        item.setProductId(productId);

        wishlistItemRepository.persist(item);
    }

    @Transactional
    public void removeProductFromWishlist(String userId, String wishlistId, String productId) {
        Wishlist wishlist = wishlistRepository.findByIdOptional(wishlistId)
                .orElseThrow(() -> new BusinessException("Wishlist not found"));

        if (!wishlist.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        wishlistItemRepository.deleteByWishlistIdAndProductId(wishlistId, productId);
    }

    @Transactional
    public WishlistDTO createWishlist(String userId, String name) {
        Wishlist wishlist = new Wishlist();
        wishlist.setUserId(userId);
        wishlist.setName(name);

        wishlistRepository.persist(wishlist);

        return toDTO(wishlist);
    }

    @Transactional
    public void deleteWishlist(String userId, String wishlistId) {
        Wishlist wishlist = wishlistRepository.findByIdOptional(wishlistId)
                .orElseThrow(() -> new BusinessException("Wishlist not found"));

        if (!wishlist.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        wishlistRepository.delete(wishlist);
    }

    private WishlistDTO toDTO(Wishlist wishlist) {
        List<WishlistItemDTO> items = wishlist.getItems().stream()
                .map(this::toItemDTO)
                .collect(Collectors.toList());

        WishlistDTO dto = new WishlistDTO();
        dto.setWishlistId(wishlist.getWishlistId());
        dto.setUserId(wishlist.getUserId());
        dto.setName(wishlist.getName());
        dto.setCreatedAt(wishlist.getCreatedAt());
        dto.setItems(items);
        return dto;
    }

    private WishlistItemDTO toItemDTO(WishlistItem item) {
        WishlistItemDTO dto = new WishlistItemDTO();
        dto.setWishlistItemId(item.getWishlistItemId());
        dto.setProductId(item.getProductId());
        dto.setAddedAt(item.getAddedAt());
        return dto;
    }
}
