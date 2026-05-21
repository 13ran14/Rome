package com.rms.controller;

import com.rms.common.Result;
import com.rms.entity.Tag;
import com.rms.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签控制器
 *
 * @author RMS
 */
@RestController
@RequestMapping("/tag")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    /**
     * 创建标签
     *
     * @param tag 标签信息
     * @return 标签ID
     */
    @PostMapping
    public Result<Long> create(@RequestBody Tag tag) {
        try {
            Long id = tagService.create(tag);
            return Result.success("标签创建成功", id);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新标签
     *
     * @param tag 标签信息
     * @return 是否成功
     */
    @PutMapping
    public Result<Boolean> update(@RequestBody Tag tag) {
        try {
            boolean success = tagService.update(tag);
            return success ? Result.success("标签更新成功", true) : Result.error("标签更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除标签
     *
     * @param id 标签ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        try {
            boolean success = tagService.delete(id);
            return success ? Result.success("标签删除成功", true) : Result.error("标签删除失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询标签
     *
     * @param id 标签ID
     * @return 标签信息
     */
    @GetMapping("/{id}")
    public Result<Tag> getById(@PathVariable Long id) {
        try {
            Tag tag = tagService.getById(id);
            return Result.success(tag);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询所有启用的标签
     *
     * @return 标签列表
     */
    @GetMapping("/enabled")
    public Result<List<Tag>> listEnabled() {
        try {
            List<Tag> tags = tagService.listEnabled();
            return Result.success(tags);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询所有标签
     *
     * @return 标签列表
     */
    @GetMapping("/list")
    public Result<List<Tag>> listAll() {
        try {
            List<Tag> tags = tagService.listAll();
            return Result.success(tags);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
