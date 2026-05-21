package com.rms.controller;

import com.rms.common.Result;
import com.rms.entity.LeaseContract;
import com.rms.service.LeaseContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 租赁合同控制器
 *
 * @author RMS
 */
@RestController
@RequestMapping("/contract")
@RequiredArgsConstructor
public class LeaseContractController {

    private final LeaseContractService contractService;

    /**
     * 创建合同
     *
     * @param contract 合同信息
     * @return 合同ID
     */
    @PostMapping
    public Result<Long> create(@RequestBody LeaseContract contract) {
        try {
            Long id = contractService.create(contract);
            return Result.success("合同创建成功", id);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新合同
     *
     * @param contract 合同信息
     * @return 是否成功
     */
    @PutMapping
    public Result<Boolean> update(@RequestBody LeaseContract contract) {
        try {
            boolean success = contractService.update(contract);
            return success ? Result.success("合同更新成功", true) : Result.error("合同更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除合同
     *
     * @param id 合同ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        try {
            boolean success = contractService.delete(id);
            return success ? Result.success("合同删除成功", true) : Result.error("合同删除失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询合同
     *
     * @param id 合同ID
     * @return 合同信息
     */
    @GetMapping("/{id}")
    public Result<LeaseContract> getById(@PathVariable Long id) {
        try {
            LeaseContract contract = contractService.getById(id);
            return Result.success(contract);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 分页查询合同
     *
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @param status 状态筛选
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer pageNum,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       @RequestParam(required = false) Integer status) {
        try {
            var result = contractService.page(pageNum, pageSize, status);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
