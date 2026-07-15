package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import com.service.*;
import com.entity.*;
import com.entity.view.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.KefangleixingEntity;
import com.entity.view.KefangleixingView;

import com.service.KefangleixingService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 客房类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@RestController
@RequestMapping("/kefangleixing")
public class KefangleixingController {
    @Autowired
    private KefangleixingService kefangleixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KefangleixingEntity kefangleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<KefangleixingEntity> ew = new EntityWrapper<KefangleixingEntity>();


        //查询结果
		PageUtils page = kefangleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kefangleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KefangleixingEntity kefangleixing,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<KefangleixingEntity> ew = new EntityWrapper<KefangleixingEntity>();

        //查询结果
		PageUtils page = kefangleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kefangleixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KefangleixingEntity kefangleixing){
       	EntityWrapper<KefangleixingEntity> ew = new EntityWrapper<KefangleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kefangleixing, "kefangleixing"));
        return R.ok().put("data", kefangleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KefangleixingEntity kefangleixing){
        EntityWrapper< KefangleixingEntity> ew = new EntityWrapper< KefangleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kefangleixing, "kefangleixing"));
		KefangleixingView kefangleixingView =  kefangleixingService.selectView(ew);
		return R.ok("查询客房类型成功").put("data", kefangleixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KefangleixingEntity kefangleixing = kefangleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kefangleixing,deSens);
        return R.ok().put("data", kefangleixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KefangleixingEntity kefangleixing = kefangleixingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kefangleixing,deSens);
        return R.ok().put("data", kefangleixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增客房类型")
    public R save(@RequestBody KefangleixingEntity kefangleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(kefangleixingService.selectCount(new EntityWrapper<KefangleixingEntity>().eq("kefangleixing", kefangleixing.getKefangleixing()))>0) {
            return R.error("客房类型已存在");
        }
        //ValidatorUtils.validateEntity(kefangleixing);
        kefangleixingService.insert(kefangleixing);
        return R.ok().put("data",kefangleixing.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增客房类型")
    @RequestMapping("/add")
    public R add(@RequestBody KefangleixingEntity kefangleixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(kefangleixingService.selectCount(new EntityWrapper<KefangleixingEntity>().eq("kefangleixing", kefangleixing.getKefangleixing()))>0) {
            return R.error("客房类型已存在");
        }
        //ValidatorUtils.validateEntity(kefangleixing);
        kefangleixingService.insert(kefangleixing);
        return R.ok().put("data",kefangleixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改客房类型")
    public R update(@RequestBody KefangleixingEntity kefangleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kefangleixing);
        //验证字段唯一性，否则返回错误信息
        if(kefangleixingService.selectCount(new EntityWrapper<KefangleixingEntity>().ne("id", kefangleixing.getId()).eq("kefangleixing", kefangleixing.getKefangleixing()))>0) {
            return R.error("客房类型已存在");
        }
        //全部更新
        kefangleixingService.updateById(kefangleixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除客房类型")
    public R delete(@RequestBody Long[] ids){
        kefangleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
