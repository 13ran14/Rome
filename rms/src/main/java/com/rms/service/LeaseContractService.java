package com.rms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rms.common.PageResult;
import com.rms.entity.LeaseContract;

/**
 * 租赁合同服务接口
 *
 * @author RMS
 */
public interface LeaseContractService {

    /**
     * 创建合同
     *
     * @param contract 合同信息
     * @return 合同ID
     */
    Long create(LeaseContract contract);

    /**
     * 更新合同
     *
     * @param contract 合同信息
     * @return 是否成功
     */
    boolean update(LeaseContract contract);

    /**
     * 删除合同
     *
     * @param id 合同ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 根据ID查询合同
     *
     * @param id 合同ID
     * @return 合同信息
     */
    LeaseContract getById(Long id);

    /**
     * 分页查询合同
     *
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @param status 状态筛选
     * @return 分页结果
     */
    PageResult<LeaseContract> page(Integer pageNum, Integer pageSize, Integer status);
}
