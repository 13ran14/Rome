package com.rms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.rms.entity.LeaseContract;
import org.apache.ibatis.annotations.Mapper;

/**
 * 租赁合同Mapper接口
 *
 * @author RMS
 */
@Mapper
public interface LeaseContractMapper extends BaseMapper<LeaseContract> {
}
