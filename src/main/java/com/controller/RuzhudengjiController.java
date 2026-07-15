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

import com.entity.RuzhudengjiEntity;
import com.entity.view.RuzhudengjiView;

import com.service.RuzhudengjiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 入住登记
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@RestController
@RequestMapping("/ruzhudengji")
public class RuzhudengjiController {
    @Autowired
    private RuzhudengjiService ruzhudengjiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,RuzhudengjiEntity ruzhudengji,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			ruzhudengji.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("shangjia")) {
			ruzhudengji.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<RuzhudengjiEntity> ew = new EntityWrapper<RuzhudengjiEntity>();


        //查询结果
		PageUtils page = ruzhudengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruzhudengji), params), params));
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
    public R list(@RequestParam Map<String, Object> params,RuzhudengjiEntity ruzhudengji,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date dengjishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date dengjishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<RuzhudengjiEntity> ew = new EntityWrapper<RuzhudengjiEntity>();
        if(dengjishijianstart!=null) ew.ge("dengjishijian", dengjishijianstart);
        if(dengjishijianend!=null) ew.le("dengjishijian", dengjishijianend);

        //查询结果
		PageUtils page = ruzhudengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ruzhudengji), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( RuzhudengjiEntity ruzhudengji){
       	EntityWrapper<RuzhudengjiEntity> ew = new EntityWrapper<RuzhudengjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( ruzhudengji, "ruzhudengji"));
        return R.ok().put("data", ruzhudengjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(RuzhudengjiEntity ruzhudengji){
        EntityWrapper< RuzhudengjiEntity> ew = new EntityWrapper< RuzhudengjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( ruzhudengji, "ruzhudengji"));
		RuzhudengjiView ruzhudengjiView =  ruzhudengjiService.selectView(ew);
		return R.ok("查询入住登记成功").put("data", ruzhudengjiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        RuzhudengjiEntity ruzhudengji = ruzhudengjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ruzhudengji,deSens);
        return R.ok().put("data", ruzhudengji);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        RuzhudengjiEntity ruzhudengji = ruzhudengjiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ruzhudengji,deSens);
        return R.ok().put("data", ruzhudengji);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增入住登记")
    public R save(@RequestBody RuzhudengjiEntity ruzhudengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ruzhudengji);
        ruzhudengjiService.insert(ruzhudengji);
        return R.ok().put("data",ruzhudengji.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增入住登记")
    @RequestMapping("/add")
    public R add(@RequestBody RuzhudengjiEntity ruzhudengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ruzhudengji);
        ruzhudengjiService.insert(ruzhudengji);
        return R.ok().put("data",ruzhudengji.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改入住登记")
    public R update(@RequestBody RuzhudengjiEntity ruzhudengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ruzhudengji);
        //全部更新
        ruzhudengjiService.updateById(ruzhudengji);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除入住登记")
    public R delete(@RequestBody Long[] ids){
        ruzhudengjiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
