package com.rms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.rms.entity.Tag;
import com.rms.mapper.TagMapper;
import com.rms.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 标签服务实现类
 *
 * @author RMS
 */
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagMapper tagMapper;

    @Override
    public Long create(Tag tag) {
        tagMapper.insert(tag);
        return tag.getId();
    }

    @Override
    public boolean update(Tag tag) {
        return tagMapper.updateById(tag) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return tagMapper.deleteById(id) > 0;
    }

    @Override
    public Tag getById(Long id) {
        return tagMapper.selectById(id);
    }

    @Override
    public List<Tag> listEnabled() {
        LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Tag::getStatus, 1);
        wrapper.orderByAsc(Tag::getSort);
        return tagMapper.selectList(wrapper);
    }

    @Override
    public List<Tag> listAll() {
        LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Tag::getSort);
        return tagMapper.selectList(wrapper);
    }
}
