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

import com.entity.MenpiaogoumaiEntity;
import com.entity.view.MenpiaogoumaiView;

import com.service.MenpiaogoumaiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 门票购买
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@RestController
@RequestMapping("/menpiaogoumai")
public class MenpiaogoumaiController {
    @Autowired
    private MenpiaogoumaiService menpiaogoumaiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MenpiaogoumaiEntity menpiaogoumai,
                @RequestParam(required = false) Double menpiaojiagestart,
                @RequestParam(required = false) Double menpiaojiageend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			menpiaogoumai.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			menpiaogoumai.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<MenpiaogoumaiEntity> ew = new EntityWrapper<MenpiaogoumaiEntity>();
        if(menpiaojiagestart!=null) ew.ge("menpiaojiage", menpiaojiagestart);
        if(menpiaojiageend!=null) ew.le("menpiaojiage", menpiaojiageend);


        //查询结果
		PageUtils page = menpiaogoumaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menpiaogoumai), params), params));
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
    public R list(@RequestParam Map<String, Object> params,MenpiaogoumaiEntity menpiaogoumai,
                @RequestParam(required = false) Double menpiaojiagestart,
                @RequestParam(required = false) Double menpiaojiageend,
                @RequestParam(required = false) Double shuliangstart,
                @RequestParam(required = false) Double shuliangend,
                @RequestParam(required = false) Double zongjiastart,
                @RequestParam(required = false) Double zongjiaend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date goumaishijianend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<MenpiaogoumaiEntity> ew = new EntityWrapper<MenpiaogoumaiEntity>();
        if(menpiaojiagestart!=null) ew.ge("menpiaojiage", menpiaojiagestart);
        if(menpiaojiageend!=null) ew.le("menpiaojiage", menpiaojiageend);
        if(shuliangstart!=null) ew.ge("shuliang", shuliangstart);
        if(shuliangend!=null) ew.le("shuliang", shuliangend);
        if(zongjiastart!=null) ew.ge("zongjia", zongjiastart);
        if(zongjiaend!=null) ew.le("zongjia", zongjiaend);
        if(goumaishijianstart!=null) ew.ge("goumaishijian", goumaishijianstart);
        if(goumaishijianend!=null) ew.le("goumaishijian", goumaishijianend);

        //查询结果
		PageUtils page = menpiaogoumaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menpiaogoumai), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MenpiaogoumaiEntity menpiaogoumai){
       	EntityWrapper<MenpiaogoumaiEntity> ew = new EntityWrapper<MenpiaogoumaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( menpiaogoumai, "menpiaogoumai"));
        return R.ok().put("data", menpiaogoumaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MenpiaogoumaiEntity menpiaogoumai){
        EntityWrapper< MenpiaogoumaiEntity> ew = new EntityWrapper< MenpiaogoumaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( menpiaogoumai, "menpiaogoumai"));
		MenpiaogoumaiView menpiaogoumaiView =  menpiaogoumaiService.selectView(ew);
		return R.ok("查询门票购买成功").put("data", menpiaogoumaiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MenpiaogoumaiEntity menpiaogoumai = menpiaogoumaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(menpiaogoumai,deSens);
        return R.ok().put("data", menpiaogoumai);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MenpiaogoumaiEntity menpiaogoumai = menpiaogoumaiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(menpiaogoumai,deSens);
        return R.ok().put("data", menpiaogoumai);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增门票购买")
    public R save(@RequestBody MenpiaogoumaiEntity menpiaogoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menpiaogoumai);
        menpiaogoumaiService.insert(menpiaogoumai);
        return R.ok().put("data",menpiaogoumai.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增门票购买")
    @RequestMapping("/add")
    public R add(@RequestBody MenpiaogoumaiEntity menpiaogoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menpiaogoumai);
        menpiaogoumaiService.insert(menpiaogoumai);
        return R.ok().put("data",menpiaogoumai.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改门票购买")
    public R update(@RequestBody MenpiaogoumaiEntity menpiaogoumai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menpiaogoumai);
        //全部更新
        menpiaogoumaiService.updateById(menpiaogoumai);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除门票购买")
    public R delete(@RequestBody Long[] ids){
        menpiaogoumaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
