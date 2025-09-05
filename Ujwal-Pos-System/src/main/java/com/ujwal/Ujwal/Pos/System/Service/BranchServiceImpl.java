package com.ujwal.Ujwal.Pos.System.Service;

import com.ujwal.Ujwal.Pos.System.Entity.Branch;
import com.ujwal.Ujwal.Pos.System.Entity.Store;
import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Interface.BranchService;
import com.ujwal.Ujwal.Pos.System.Mapper.BranchMapper;
import com.ujwal.Ujwal.Pos.System.PayLoad.BranchDto;
import com.ujwal.Ujwal.Pos.System.Repository.BranchRepository;
import com.ujwal.Ujwal.Pos.System.Repository.StoreRepository;
import com.ujwal.Ujwal.Pos.System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BranchServiceImpl implements BranchService {

    @Autowired
    private BranchRepository branchRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public BranchDto createBranch(BranchDto branchDto, User user) {
        Store store = storeRepository.findById(branchDto.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found: " + branchDto.getStoreId()));
        User manager = userRepository.findById(branchDto.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found: " + branchDto.getManagerId()));

        Branch branch = BranchMapper.toEntity(branchDto, store, manager);
        branch = branchRepository.save(branch);
        return BranchMapper.toDto(branch);
    }

    @Override
    public BranchDto updateBranch(Long id, BranchDto branchDto, User user) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found: " + id));

        Store store = storeRepository.findById(branchDto.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found: " + branchDto.getStoreId()));
        User manager = userRepository.findById(branchDto.getManagerId())
                .orElseThrow(() -> new RuntimeException("Manager not found: " + branchDto.getManagerId()));

        BranchMapper.updateEntity(branchDto, branch, store, manager);
        branch = branchRepository.save(branch);
        return BranchMapper.toDto(branch);
    }

    @Override
    public BranchDto deleteBranch(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found: " + id));
        BranchDto dto = BranchMapper.toDto(branch);
        branchRepository.delete(branch);
        return dto;
    }

    @Override
    public List<BranchDto> getAllBranchesByStoreId(Long storeId) {
        List<Branch> branches = branchRepository.findByStoreId(storeId);
        return branches.stream().map(BranchMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public BranchDto getBranchById(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Branch not found: " + id));
        return BranchMapper.toDto(branch);
    }
}
