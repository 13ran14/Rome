package com.rms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.rms.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统用户Mapper接口
 *
 * @author RMS
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}
