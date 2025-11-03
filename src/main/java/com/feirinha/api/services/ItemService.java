package com.feirinha.api.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.feirinha.api.dtos.ItemDTO;
import com.feirinha.api.models.ItemModel;
import com.feirinha.api.repositories.ItemRepository;

@Service
public class ItemService {

    final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<ItemModel> getItems() {
        return itemRepository.findAll();
    }

    public Optional<ItemModel> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    public Optional<ItemModel> createItem(ItemDTO body) {
        if (itemRepository.existsByName(body.getName())) {
            return Optional.empty(); 
        }
        ItemModel item = new ItemModel(body);
        itemRepository.save(item);
        return Optional.of(item);
    }

    public Optional<ItemModel> updateItem(Long id, ItemDTO body) {
        Optional<ItemModel> existingItem = itemRepository.findById(id);
        if (!existingItem.isPresent()) {
            return Optional.empty(); 
        }

        if (itemRepository.existsByName(body.getName()) &&
            !existingItem.get().getName().equals(body.getName())) {
            return Optional.empty();
        }

        ItemModel updatedItem = existingItem.get();
        updatedItem.setName(body.getName());
        updatedItem.setQuantity(body.getQuantity());
        itemRepository.save(updatedItem);

        return Optional.of(updatedItem);
    }

    public boolean deleteItem(Long id) {
        Optional<ItemModel> item = itemRepository.findById(id);
        if (!item.isPresent()) {
            return false;
        }
        itemRepository.deleteById(id);
        return true;
    }
}
