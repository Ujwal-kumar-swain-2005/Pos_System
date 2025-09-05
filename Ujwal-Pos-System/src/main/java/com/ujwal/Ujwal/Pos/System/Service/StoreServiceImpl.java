package com.ujwal.Ujwal.Pos.System.Service;

import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.Entity.StoreContact;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Entity.UserRole;
import com.ujwal.Ujwal.Pos.System.Exception.UnauthorizedException;
import com.ujwal.Ujwal.Pos.System.Interface.StoreService;
import com.ujwal.Ujwal.Pos.System.Mapper.StoreMapper;
import com.ujwal.Ujwal.Pos.System.PayLoad.StoreDto;
import com.ujwal.Ujwal.Pos.System.Repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoreServiceImpl implements StoreService {

    @Autowired
    private StoreRepository storeRepository;

    @Override
    public StoreDto createStore(StoreDto storeDTO, User user) {
        if(user.getUserRole()!= UserRole.ROLE_STORE_MANGER){
            throw new RuntimeException("Only users with STORE_MANGER role can create stores");
        }
        Store store = StoreMapper.toEntity(storeDTO);
        store.setUser(user);

        return StoreMapper.toDto(storeRepository.save(store));
    }

    @Override
    public StoreDto getStoreById(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Store not found"));
        return StoreMapper.toDto(store);
    }

    @Override
    public List<StoreDto> getAllStores() {
        return storeRepository.findAll()
                .stream()
                .map(StoreMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public StoreDto getStoreByAdmin(User user) {
        Store store = null;
        if (store == null) {
            throw new RuntimeException("No store found for this admin");
        }
        return StoreMapper.toDto(store);
    }

    @Transactional
    @Override
    public StoreDto updateStore(Long storeId, StoreDto storeDTO, Long userId, String userRole) throws UnauthorizedException {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new RuntimeException("Store not found"));

        if (!isAuthorizedToUpdateStore(store, userId, userRole)) {
            throw new UnauthorizedException("You are not authorized to update this store");
        }

        StoreMapper.updateEntity(storeDTO, store);

        if (storeDTO.getStoreContact() != null) {
            if (store.getStoreContact() == null) {
                store.setStoreContact(new StoreContact());
            }
            StoreContact dtoContact = storeDTO.getStoreContact();
            StoreContact entityContact = store.getStoreContact();
            entityContact.setEmail(dtoContact.getEmail());
            entityContact.setPhone(dtoContact.getPhone());
            entityContact.setMessage(dtoContact.getMessage());
        }

        if (storeDTO.getStoreStatus() != null) {
            store.setStoreStatus(storeDTO.getStoreStatus());
        }

        store = storeRepository.save(store);
        return StoreMapper.toDto(store);
    }

    private boolean isAuthorizedToUpdateStore(Store store, Long userId, String userRole) {

        if ("ADMIN".equals(userRole) || "SUPER_ADMIN".equals(userRole)) {
            return true;
        }

        if ("STORE_MANAGER".equals(userRole)) {
            return store.getUser().getId() != null && store.getUser().getId().equals(userId);
        }

        return false;
    }
    @Override
    public StoreDto deleteStore(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Store not found"));
        StoreDto storeDto = StoreMapper.toDto(store);
        storeRepository.delete(store);
        return storeDto;
    }

    @Override
    public StoreDto getStoreByEmployee(Long id) {
        Store store = null;
        if (store == null) {
            throw new RuntimeException("No store found for this employee");
        }
        return StoreMapper.toDto(store);
    }
}
