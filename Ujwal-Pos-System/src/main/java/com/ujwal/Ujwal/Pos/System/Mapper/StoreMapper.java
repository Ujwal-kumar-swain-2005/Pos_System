package com.ujwal.Ujwal.Pos.System.Mapper;

import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.PayLoad.StoreDto;

public class StoreMapper {

    public static StoreDto toDto(Store store) {
        if (store == null) {
            return null;
        }
        StoreDto storeDto = new StoreDto();
        storeDto.setId(store.getId());
        storeDto.setBrand(store.getBrand());
        storeDto.setDescription(store.getDescription());
        storeDto.setCreatedAt(store.getCreatedAt());
        storeDto.setUpdatedAt(store.getUpdatedAt());
        storeDto.setStoreType(store.getStoreType());
        storeDto.setStoreStatus(store.getStoreStatus());
        storeDto.setStoreContact(store.getStoreContact());
        storeDto.setUser(store.getUser());
        return storeDto;
    }

    public static Store toEntity(StoreDto storeDto) {
        if (storeDto == null) {
            return null;
        }
        Store store = new Store();
        store.setId(storeDto.getId());
        store.setBrand(storeDto.getBrand());
        store.setDescription(storeDto.getDescription());
        store.setCreatedAt(storeDto.getCreatedAt());
        store.setUpdatedAt(storeDto.getUpdatedAt());
        store.setStoreType(storeDto.getStoreType());
        store.setStoreStatus(storeDto.getStoreStatus());
        store.setStoreContact(storeDto.getStoreContact());
        store.setUser(storeDto.getUser());
        return store;
    }

    public static void updateEntity(StoreDto storeDto, Store store) {
        if (storeDto == null || store == null) {
            return;
        }
        store.setBrand(storeDto.getBrand());
        store.setDescription(storeDto.getDescription());
        store.setUpdatedAt(storeDto.getUpdatedAt());
        store.setStoreType(storeDto.getStoreType());
        store.setStoreStatus(storeDto.getStoreStatus());
        store.setUser(storeDto.getUser());
        store.setStoreContact(storeDto.getStoreContact());
    }
}
