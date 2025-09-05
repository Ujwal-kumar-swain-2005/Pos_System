package com.ujwal.Ujwal.Pos.System.Repository;

import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.Entity.StoreStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {

    List<Store> findByStoreStatus(StoreStatus status);

    List<Store> findByBrandContainingIgnoreCase(String brand);


    Store findByUserId(Long employeeId);
}
