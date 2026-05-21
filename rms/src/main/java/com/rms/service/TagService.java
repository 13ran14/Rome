package com.rms.service;

import com.rms.entity.Tag;

import java.util.List;

/**
 * 标签服务接口
 *
 * @author RMS
 */
public interface TagService {

    /**
     * 创建标签
     *
     * @param tag 标签信息
     * @return 标签ID
     */
    Long create(Tag tag);

    /**
     * 更新标签
     *
     * @param tag 标签信息
     * @return 是否成功
     */
    boolean update(Tag tag);

    /**
     * 删除标签
     *
     * @param id 标签ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 根据ID查询标签
     *
     * @param id 标签ID
     * @return 标签信息
     */
    Tag getById(Long id);

    /**
     * 查询所有启用的标签
     *
     * @return 标签列表
     */
    List<Tag> listEnabled();

    /**
     * 查询所有标签
     *
     * @return 标签列表
     */
    List<Tag> listAll();
}
