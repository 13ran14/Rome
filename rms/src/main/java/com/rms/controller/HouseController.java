package com.rms.controller;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import com.rms.common.PageResult;
import com.rms.common.Result;
import com.rms.dto.HouseDTO;
import com.rms.dto.HouseQueryDTO;
import com.rms.entity.HouseInfo;
import com.rms.service.HouseInfoService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 房源控制器
 *
 * @author RMS
 */
@RestController
@RequestMapping("/house")
@RequiredArgsConstructor
public class HouseController {

    private final HouseInfoService houseInfoService;

    /**
     * 创建房源（带图片）
     *
     * @param houseDTO 房源信息和图片
     * @return 房源ID
     */
    @PostMapping
    public Result<Long> create(@ModelAttribute HouseDTO houseDTO) {
        try {
            Long id = houseInfoService.createWithImages(houseDTO);
            return Result.success("房源创建成功", id);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新房源（带图片）
     *
     * @param houseDTO 房源信息和图片
     * @return 是否成功
     */
    @PostMapping("/update")
    public Result<Boolean> update(@ModelAttribute HouseDTO houseDTO) {
        try {
            boolean success = houseInfoService.updateWithImages(houseDTO);
            return success ? Result.success("房源更新成功", true) : Result.error("房源更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除房源
     *
     * @param id 房源ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        try {
            boolean success = houseInfoService.delete(id);
            return success ? Result.success("房源删除成功", true) : Result.error("房源删除失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询房源（包含图片）
     *
     * @param id 房源ID
     * @return 房源信息
     */
    @GetMapping("/{id}")
    public Result<HouseInfo> getById(@PathVariable Long id) {
        try {
            HouseInfo houseInfo = houseInfoService.getByIdWithMedia(id);
            return Result.success(houseInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 分页查询房源(中介端)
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
            PageResult<HouseInfo> result = houseInfoService.pageByAgent(queryDTO, pageNum, pageSize);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 上下架房源
     *
     * @param id 房源ID
     * @param status 状态: 1-上架, 0-下架
     * @return 是否成功
     */
    @PostMapping("/{id}/status")
    public Result<Boolean> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        try {
            boolean success = houseInfoService.updateStatus(id, status);
            return success ? Result.success("操作成功", true) : Result.error("操作失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 生成分享码
     *
     * @param id 房源ID
     * @return 分享码
     */
    @PostMapping("/{id}/share")
    public Result<String> generateShareCode(@PathVariable Long id) {
        try {
            String shareCode = houseInfoService.generateShareCode(id);
            return Result.success("分享码生成成功", shareCode);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 导出房源数据为Excel
     *
     * @param queryDTO 查询条件
     * @param response HTTP响应
     */
    @GetMapping("/export")
    public void exportHouses(HouseQueryDTO queryDTO, HttpServletResponse response) {
        try {
            // 查询数据
            List<HouseInfo> houseList = houseInfoService.exportHouses(queryDTO);
            
            // 生成Excel
            Workbook workbook = ExcelExportUtil.exportExcel(new ExportParams("房源数据", "房源列表"), HouseInfo.class, houseList);
            // 设置响应头
            String fileName = URLEncoder.encode("房源数据.xlsx", StandardCharsets.UTF_8.toString());
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            
            // 输出到响应流
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException("导出失败", e);
        }
    }

    /**
     * 从Excel导入房源数据
     *
     * @param file Excel文件
     * @return 导入结果
     */
    @PostMapping("/import")
    public Result<String> importHouses(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Result.error("请选择要导入的文件");
            }
            
            // 检查文件格式
            String fileName = file.getOriginalFilename();
            if (fileName == null || (!fileName.endsWith(".xlsx") && !fileName.endsWith(".xls"))) {
                return Result.error("只支持 .xlsx 和 .xls 格式的 Excel 文件");
            }
            
            // 使用 EasyPoi 导入 Excel
            ImportParams importParams = new ImportParams();
            importParams.setHeadRows(1); // 表头行数（第1行表头名 + 第2行列名 = 2行）
            importParams.setTitleRows(1); // 标题行数（第1行表头名）
            List<HouseInfo> houseList = ExcelImportUtil.importExcel(file.getInputStream(), HouseInfo.class, importParams);
            
            if (houseList.isEmpty()) {
                return Result.error("Excel 文件为空");
            }
            
            // 调用 Service 导入数据
            int successCount = houseInfoService.importHouses(houseList);
            
            return Result.success("成功导入 " + successCount + " 条房源数据", "导入成功");
        } catch (Exception e) {
            return Result.error("导入失败：" + e.getMessage());
        }
    }
}
