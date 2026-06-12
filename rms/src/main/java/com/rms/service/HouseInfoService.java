package com.rms.service;

import com.rms.common.PageResult;
import com.rms.dto.HouseDTO;
import com.rms.dto.HouseQueryDTO;
import com.rms.entity.HouseInfo;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 房源服务接口
 *
 * @author RMS
 */
public interface HouseInfoService {

    /**
     * 创建房源（带图片）
     *
     * @param houseDTO 房源信息和图片
     * @return 房源ID
     */
    Long createWithImages(HouseDTO houseDTO);

    /**
     * 更新房源（带图片）
     *
     * @param houseDTO 房源信息和图片
     * @return 是否成功
     */
    boolean updateWithImages(HouseDTO houseDTO);

    /**
     * 删除房源
     *
     * @param id 房源ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 根据ID查询房源（包含图片）
     *
     * @param id 房源ID
     * @return 房源信息
     */
    HouseInfo getByIdWithMedia(Long id);

    /**
     * 分页查询房源(中介端)
     *
     * @param queryDTO 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<HouseInfo> pageByAgent(HouseQueryDTO queryDTO, Integer pageNum, Integer pageSize);

    /**
     * 分页查询房源(租客端-公开)
     *
     * @param queryDTO 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<HouseInfo> pagePublic(HouseQueryDTO queryDTO, Integer pageNum, Integer pageSize);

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
