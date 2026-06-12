package com.rms.controller;

import com.rms.common.PageResult;
import com.rms.common.Result;
import com.rms.dto.HouseQueryDTO;
import com.rms.entity.HouseInfo;
import com.rms.service.HouseInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 公开房源控制器(租客端)
 *
 * @author RMS
 */
@RestController
@RequestMapping("/house/public")
@RequiredArgsConstructor
public class PublicHouseController {

    private final HouseInfoService houseInfoService;

    /**
     * 分页查询房源(租客端-公开)
     *
     * @param queryDTO 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<PageResult<HouseInfo>> page(HouseQueryDTO queryDTO,
                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            PageResult<HouseInfo> result = houseInfoService.pagePublic(queryDTO, pageNum, pageSize);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询房源详情（包含图片）
     *
     * @param id 房源ID
     * @return 房源信息
     */
    @GetMapping("/{id}")
    public Result<HouseInfo> detail(@PathVariable Long id) {
        try {
            // 增加浏览次数
            houseInfoService.incrementViewCount(id);
            
            HouseInfo houseInfo = houseInfoService.getByIdWithMedia(id);
            return Result.success(houseInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据分享码查询房源
     *
     * @param shareCode 分享码
     * @return 房源信息
     */
    @GetMapping("/share/{shareCode}")
    public Result<HouseInfo> getByShareCode(@PathVariable String shareCode) {
        try {
            HouseInfo houseInfo = houseInfoService.getByShareCode(shareCode);
            if (houseInfo == null) {
                return Result.error("房源不存在或已下架");
            }
            // 增加浏览次数
            houseInfoService.incrementViewCount(houseInfo.getId());
            return Result.success(houseInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
