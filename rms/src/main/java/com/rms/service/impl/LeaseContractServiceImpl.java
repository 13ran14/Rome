package com.rms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rms.common.PageResult;
import com.rms.common.UserContext;
import com.rms.entity.LeaseContract;
import com.rms.mapper.LeaseContractMapper;
import com.rms.service.LeaseContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * 租赁合同服务实现类
 *
 * @author RMS
 */
@Service
@RequiredArgsConstructor
public class LeaseContractServiceImpl implements LeaseContractService {

    private final LeaseContractMapper contractMapper;

    /**
     * 创建合同
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(LeaseContract contract) {
        // 设置中介ID
        contract.setAgentId(UserContext.getCurrentUserId());
        
        // 生成合同编号
        String contractNo = "HT" + System.currentTimeMillis();
        contract.setContractNo(contractNo);
        
        // 默认状态为进行中
        if (contract.getStatus() == null) {
            contract.setStatus(1);
        }
        
        contractMapper.insert(contract);
        return contract.getId();
    }

    /**
     * 更新合同
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(LeaseContract contract) {
        // 验证权限
        LeaseContract existContract = contractMapper.selectById(contract.getId());
        if (existContract == null) {
            throw new RuntimeException("合同不存在");
        }
        if (!existContract.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权操作");
        }
        
        return contractMapper.updateById(contract) > 0;
    }

    /**
     * 删除合同
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long id) {
        // 验证权限
        LeaseContract existContract = contractMapper.selectById(id);
        if (existContract == null) {
            throw new RuntimeException("合同不存在");
        }
        if (!existContract.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权操作");
        }
        
        return contractMapper.deleteById(id) > 0;
    }

    /**
     * 根据ID查询合同
     */
    @Override
    public LeaseContract getById(Long id) {
        LeaseContract contract = contractMapper.selectById(id);
        if (contract == null) {
            throw new RuntimeException("合同不存在");
        }
        // 验证权限
        if (!contract.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权查看");
        }
        return contract;
    }

    /**
     * 分页查询合同
     */
    @Override
    public PageResult<LeaseContract> page(Integer pageNum, Integer pageSize, Integer status) {
        LambdaQueryWrapper<LeaseContract> wrapper = new LambdaQueryWrapper<>();
        // 只查询当前中介的合同
        wrapper.eq(LeaseContract::getAgentId, UserContext.getCurrentUserId());
        
        // 状态筛选
        if (status != null) {
            wrapper.eq(LeaseContract::getStatus, status);
        }
        
        // 按创建时间倒序
        wrapper.orderByDesc(LeaseContract::getCreateTime);
        
        Page<LeaseContract> page = new Page<>(pageNum, pageSize);
        Page<LeaseContract> result = contractMapper.selectPage(page, wrapper);
        
        return new PageResult<>(result.getTotal(), (int) result.getCurrent(), (int) result.getSize(), result.getRecords());
    }
}
