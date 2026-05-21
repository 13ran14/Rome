package com.rms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.rms.entity.Tag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签Mapper接口
 *
 * @author RMS
 */
@Mapper
public interface TagMapper extends BaseMapper<Tag> {
}
