package com.ujwal.Ujwal.Pos.System.Mapper;

import com.ujwal.Ujwal.Pos.System.Entity.Branch;
import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.PayLoad.BranchDto;

public class BranchMapper {

    public static BranchDto toDto(Branch branch) {
        if (branch == null) return null;

        BranchDto dto = new BranchDto();
        dto.setId(branch.getId());
        dto.setName(branch.getName());
        dto.setAddress(branch.getAddress());
        dto.setPhone(branch.getPhone());
        dto.setEmail(branch.getEmail());
        dto.setWorkingDays(branch.getWorkingDays());
        dto.setCreatedAt(branch.getCreatedAt());
        dto.setUpdatedAt(branch.getUpdatedAt());
        dto.setOpenAt(branch.getOpenAt());
        dto.setClosedAt(branch.getClosedAt());
        dto.setStoreDto(StoreMapper.toDto(branch.getStore()));
        dto.setStoreId(branch.getStore() != null ? branch.getStore().getId() : null);
        dto.setManagerId(branch.getManager() != null ? branch.getManager().getId() : null);
        return dto;
    }
    public static Branch toEntity(BranchDto dto, Store store, User manager) {
        if (dto == null) return null;

        Branch branch = new Branch();
        branch.setId(dto.getId());
        branch.setName(dto.getName());
        branch.setAddress(dto.getAddress());
        branch.setPhone(dto.getPhone());
        branch.setEmail(dto.getEmail());
        branch.setWorkingDays(dto.getWorkingDays());
        branch.setCreatedAt(dto.getCreatedAt());
        branch.setStore(StoreMapper.toEntity(dto.getStoreDto()));
        branch.setUpdatedAt(dto.getUpdatedAt());
        branch.setOpenAt(dto.getOpenAt());
        branch.setClosedAt(dto.getClosedAt());
        branch.setStore(store);
        branch.setManager(manager);
        return branch;
    }

    public static void updateEntity(BranchDto dto, Branch branch, Store store, User manager) {
        if (dto == null || branch == null) return;
        branch.setName(dto.getName());
        branch.setAddress(dto.getAddress());
        branch.setPhone(dto.getPhone());
        branch.setEmail(dto.getEmail());
        branch.setWorkingDays(dto.getWorkingDays());
        branch.setOpenAt(dto.getOpenAt());
        branch.setClosedAt(dto.getClosedAt());
        branch.setStore(StoreMapper.toEntity(dto.getStoreDto()));
        if (store != null) {
            branch.setStore(store);
        }
        if (manager != null) {
            branch.setManager(manager);
        }
    }
}
