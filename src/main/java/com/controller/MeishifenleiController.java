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

import com.entity.MeishifenleiEntity;
import com.entity.view.MeishifenleiView;

import com.service.MeishifenleiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 美食分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
@RestController
@RequestMapping("/meishifenlei")
public class MeishifenleiController {
    @Autowired
    private MeishifenleiService meishifenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MeishifenleiEntity meishifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<MeishifenleiEntity> ew = new EntityWrapper<MeishifenleiEntity>();


        //查询结果
		PageUtils page = meishifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, meishifenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,MeishifenleiEntity meishifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<MeishifenleiEntity> ew = new EntityWrapper<MeishifenleiEntity>();

        //查询结果
		PageUtils page = meishifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, meishifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MeishifenleiEntity meishifenlei){
       	EntityWrapper<MeishifenleiEntity> ew = new EntityWrapper<MeishifenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( meishifenlei, "meishifenlei"));
        return R.ok().put("data", meishifenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MeishifenleiEntity meishifenlei){
        EntityWrapper< MeishifenleiEntity> ew = new EntityWrapper< MeishifenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( meishifenlei, "meishifenlei"));
		MeishifenleiView meishifenleiView =  meishifenleiService.selectView(ew);
		return R.ok("查询美食分类成功").put("data", meishifenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MeishifenleiEntity meishifenlei = meishifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(meishifenlei,deSens);
        return R.ok().put("data", meishifenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MeishifenleiEntity meishifenlei = meishifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(meishifenlei,deSens);
        return R.ok().put("data", meishifenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增美食分类")
    public R save(@RequestBody MeishifenleiEntity meishifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(meishifenleiService.selectCount(new EntityWrapper<MeishifenleiEntity>().eq("meishifenlei", meishifenlei.getMeishifenlei()))>0) {
            return R.error("美食分类已存在");
        }
        //ValidatorUtils.validateEntity(meishifenlei);
        meishifenleiService.insert(meishifenlei);
        return R.ok().put("data",meishifenlei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增美食分类")
    @RequestMapping("/add")
    public R add(@RequestBody MeishifenleiEntity meishifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(meishifenleiService.selectCount(new EntityWrapper<MeishifenleiEntity>().eq("meishifenlei", meishifenlei.getMeishifenlei()))>0) {
            return R.error("美食分类已存在");
        }
        //ValidatorUtils.validateEntity(meishifenlei);
        meishifenleiService.insert(meishifenlei);
        return R.ok().put("data",meishifenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改美食分类")
    public R update(@RequestBody MeishifenleiEntity meishifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(meishifenlei);
        //验证字段唯一性，否则返回错误信息
        if(meishifenleiService.selectCount(new EntityWrapper<MeishifenleiEntity>().ne("id", meishifenlei.getId()).eq("meishifenlei", meishifenlei.getMeishifenlei()))>0) {
            return R.error("美食分类已存在");
        }
        //全部更新
        meishifenleiService.updateById(meishifenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除美食分类")
    public R delete(@RequestBody Long[] ids){
        meishifenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
