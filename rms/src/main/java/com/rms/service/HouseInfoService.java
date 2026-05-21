package com.rms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rms.common.PageResult;
import com.rms.dto.HouseQueryDTO;
import com.rms.entity.HouseInfo;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 房源服务接口
 *
 * @author RMS
 */
public interface HouseInfoService {

    /**
     * 创建房源
     *
     * @param houseInfo 房源信息
     * @return 房源ID
     */
    Long create(HouseInfo houseInfo);

    /**
     * 更新房源
     *
     * @param houseInfo 房源信息
     * @return 是否成功
     */
    boolean update(HouseInfo houseInfo);

    /**
     * 删除房源
     *
     * @param id 房源ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 根据ID查询房源
     *
     * @param id 房源ID
     * @return 房源信息
     */
    HouseInfo getById(Long id);

    /**
     * 分页查询房源(中介端)
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<HouseInfo> pageByAgent(HouseQueryDTO queryDTO);

    /**
     * 分页查询房源(租客端-公开)
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<HouseInfo> pagePublic(HouseQueryDTO queryDTO);

    /**
     * 根据分享码查询房源
     *
     * @param shareCode 分享码
     * @return 房源信息
     */
    HouseInfo getByShareCode(String shareCode);

    /**
     * 上下架房源
     *
     * @param id 房源ID
     * @param status 状态: 1-上架, 0-下架
     * @return 是否成功
     */
    boolean updateStatus(Long id, Integer status);

    /**
     * 增加浏览次数
     *
     * @param id 房源ID
     */
    void incrementViewCount(Long id);

    /**
     * 生成分享码
     *
     * @param id 房源ID
     * @return 分享码
     */
    String generateShareCode(Long id);

    /**
     * 导出房源数据（根据查询条件）
     *
     * @param queryDTO 查询条件
     * @return 房源列表
     */
    List<HouseInfo> exportHouses(HouseQueryDTO queryDTO);

    /**
     * 导入房源数据
     *
     * @param houseList 房源列表
     * @return 成功导入的房源数量
     */
    @Transactional(rollbackFor = Exception.class)
    int importHouses(List<HouseInfo> houseList);
}
