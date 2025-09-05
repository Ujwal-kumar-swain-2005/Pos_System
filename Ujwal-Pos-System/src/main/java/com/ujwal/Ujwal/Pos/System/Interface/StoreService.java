package com.ujwal.Ujwal.Pos.System.Interface;

import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Exception.UnauthorizedException;
import com.ujwal.Ujwal.Pos.System.PayLoad.StoreDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface StoreService {

    StoreDto createStore(StoreDto storeDTO, User user);

    StoreDto getStoreById(Long id);

    List<StoreDto> getAllStores();

    StoreDto getStoreByAdmin(User user);


    @Transactional
    StoreDto updateStore(Long storeId, StoreDto storeDTO, Long userId, String userRole) throws UnauthorizedException;

    StoreDto deleteStore(Long id);

    StoreDto getStoreByEmployee(Long id);

}
