package com.rms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rms.common.PageResult;
import com.rms.common.UserContext;
import com.rms.dto.HouseQueryDTO;
import com.rms.entity.HouseInfo;
import com.rms.mapper.HouseInfoMapper;
import com.rms.service.HouseInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

/**
 * 房源服务实现类
 *
 * @author RMS
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HouseInfoServiceImpl implements HouseInfoService {

    private final HouseInfoMapper houseInfoMapper;

    /**
     * 创建房源
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long create(HouseInfo houseInfo) {
        // 设置中介ID(数据隔离)
        houseInfo.setAgentId(UserContext.getCurrentUserId());
        houseInfo.setStatus(1); // 默认上架
        houseInfo.setViewCount(0);
        houseInfo.setShareCode(generateUniqueCode());
        
        houseInfoMapper.insert(houseInfo);
        return houseInfo.getId();
    }

    /**
     * 更新房源
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(HouseInfo houseInfo) {
        // 验证权限
        HouseInfo existHouse = houseInfoMapper.selectById(houseInfo.getId());
        if (existHouse == null) {
            throw new RuntimeException("房源不存在");
        }
        if (!existHouse.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权操作");
        }
        
        return houseInfoMapper.updateById(houseInfo) > 0;
    }

    /**
     * 删除房源
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Long id) {
        // 验证权限
        HouseInfo existHouse = houseInfoMapper.selectById(id);
        if (existHouse == null) {
            throw new RuntimeException("房源不存在");
        }
        if (!existHouse.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权操作");
        }
        
        return houseInfoMapper.deleteById(id) > 0;
    }

    /**
     * 根据ID查询房源
     */
    @Override
    public HouseInfo getById(Long id) {
        return houseInfoMapper.selectById(id);
    }

    /**
     * 分页查询房源(中介端)
     */
    @Override
    public PageResult<HouseInfo> pageByAgent(HouseQueryDTO queryDTO) {
        LambdaQueryWrapper<HouseInfo> wrapper = buildQueryWrapper(queryDTO);
        // 只查询当前中介的房源
        wrapper.eq(HouseInfo::getAgentId, UserContext.getCurrentUserId());
        
        Page<HouseInfo> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        Page<HouseInfo> result = houseInfoMapper.selectPage(page, wrapper);
        
        return new PageResult<>(result.getTotal(), (int) result.getCurrent(), (int) result.getSize(), result.getRecords());
    }

    /**
     * 分页查询房源(租客端-公开)
     */
    @Override
    public PageResult<HouseInfo> pagePublic(HouseQueryDTO queryDTO) {
        LambdaQueryWrapper<HouseInfo> wrapper = buildQueryWrapper(queryDTO);
        // 只查询上架状态的房源
        wrapper.eq(HouseInfo::getStatus, 1);
        
        Page<HouseInfo> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        Page<HouseInfo> result = houseInfoMapper.selectPage(page, wrapper);
        
        return new PageResult<>(result.getTotal(), (int) result.getCurrent(), (int) result.getSize(), result.getRecords());
    }

    /**
     * 根据分享码查询房源
     */
    @Override
    public HouseInfo getByShareCode(String shareCode) {
        LambdaQueryWrapper<HouseInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HouseInfo::getShareCode, shareCode);
        return houseInfoMapper.selectOne(wrapper);
    }

    /**
     * 上下架房源
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Long id, Integer status) {
        // 验证权限
        HouseInfo existHouse = houseInfoMapper.selectById(id);
        if (existHouse == null) {
            throw new RuntimeException("房源不存在");
        }
        if (!existHouse.getAgentId().equals(UserContext.getCurrentUserId())) {
            throw new RuntimeException("无权操作");
        }
        
        HouseInfo houseInfo = new HouseInfo();
        houseInfo.setId(id);
        houseInfo.setStatus(status);
        return houseInfoMapper.updateById(houseInfo) > 0;
    }

    /**
     * 增加浏览次数
     */
    @Override
    public void incrementViewCount(Long id) {
        HouseInfo houseInfo = houseInfoMapper.selectById(id);
        if (houseInfo != null) {
            houseInfo.setViewCount(houseInfo.getViewCount() + 1);
            houseInfoMapper.updateById(houseInfo);
        }
    }

    /**
     * 生成分享码
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String generateShareCode(Long id) {
        HouseInfo houseInfo = houseInfoMapper.selectById(id);
        if (houseInfo == null) {
            throw new RuntimeException("房源不存在");
        }
        
        String shareCode = generateUniqueCode();
        houseInfo.setShareCode(shareCode);
        houseInfoMapper.updateById(houseInfo);
        
        return shareCode;
    }

    /**
     * 构建查询条件
     */
    private LambdaQueryWrapper<HouseInfo> buildQueryWrapper(HouseQueryDTO queryDTO) {
        LambdaQueryWrapper<HouseInfo> wrapper = new LambdaQueryWrapper<>();
        
        // 关键词搜索(标题/地址/小区)
        if (StringUtils.hasText(queryDTO.getKeyword())) {
            wrapper.and(w -> w.like(HouseInfo::getTitle, queryDTO.getKeyword())
                    .or().like(HouseInfo::getAddress, queryDTO.getKeyword())
                    .or().like(HouseInfo::getCommunity, queryDTO.getKeyword()));
        }
        
        // 城市筛选
        if (StringUtils.hasText(queryDTO.getCity())) {
            wrapper.eq(HouseInfo::getCity, queryDTO.getCity());
        }
        
        // 行政区筛选
        if (StringUtils.hasText(queryDTO.getDistrict())) {
            wrapper.eq(HouseInfo::getDistrict, queryDTO.getDistrict());
        }
        
        // 价格区间筛选
        if (queryDTO.getMinPrice() != null) {
            wrapper.ge(HouseInfo::getPrice, queryDTO.getMinPrice());
        }
        if (queryDTO.getMaxPrice() != null) {
            wrapper.le(HouseInfo::getPrice, queryDTO.getMaxPrice());
        }
        
        // 面积区间筛选
        if (queryDTO.getMinArea() != null) {
            wrapper.ge(HouseInfo::getArea, queryDTO.getMinArea());
        }
        if (queryDTO.getMaxArea() != null) {
            wrapper.le(HouseInfo::getArea, queryDTO.getMaxArea());
        }
        
        // 户型筛选
        if (StringUtils.hasText(queryDTO.getLayout())) {
            wrapper.eq(HouseInfo::getLayout, queryDTO.getLayout());
        }
        
        // 状态筛选
        if (queryDTO.getStatus() != null) {
            wrapper.eq(HouseInfo::getStatus, queryDTO.getStatus());
        }
        
        // 按创建时间倒序
        wrapper.orderByDesc(HouseInfo::getCreateTime);
        
        return wrapper;
    }

    /**
     * 生成唯一码
     */
    private String generateUniqueCode() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }

    /**
     * 导出房源数据（根据查询条件）
     */
    @Override
    public List<HouseInfo> exportHouses(HouseQueryDTO queryDTO) {
        // 构建查询条件（复用已有的方法）
        LambdaQueryWrapper<HouseInfo> wrapper = buildQueryWrapper(queryDTO);
        // 只查询当前中介的房源
        wrapper.eq(HouseInfo::getAgentId, UserContext.getCurrentUserId());
        
        // 查询所有符合条件的数据（不分页）
        return houseInfoMapper.selectList(wrapper);
    }

    /**
     * 导入房源数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int importHouses(List<HouseInfo> houseList) {
        Long currentAgentId = UserContext.getCurrentUserId();
        int successCount = 0;
        
        for (HouseInfo house : houseList) {
            try {
                house.setAgentId(currentAgentId);
                house.setStatus(house.getStatus() != null ? house.getStatus() : 1); // 默认上架
                house.setViewCount(0);
                house.setShareCode(generateUniqueCode());
                
                // 插入数据库
                houseInfoMapper.insert(house);
                successCount++;
            } catch (Exception e) {
                // 记录错误但继续导入其他数据
                log.error("导入房源失败：{}", house.getTitle(), e);
            }
        }
        
        return successCount;
    }
}
