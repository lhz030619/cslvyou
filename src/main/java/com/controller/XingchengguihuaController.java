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

import com.entity.XingchengguihuaEntity;
import com.entity.view.XingchengguihuaView;

import com.service.XingchengguihuaService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 行程规划
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@RestController
@RequestMapping("/xingchengguihua")
public class XingchengguihuaController {
    @Autowired
    private XingchengguihuaService xingchengguihuaService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XingchengguihuaEntity xingchengguihua,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			xingchengguihua.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<XingchengguihuaEntity> ew = new EntityWrapper<XingchengguihuaEntity>();


        //查询结果
		PageUtils page = xingchengguihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xingchengguihua), params), params));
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
    public R list(@RequestParam Map<String, Object> params,XingchengguihuaEntity xingchengguihua,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<XingchengguihuaEntity> ew = new EntityWrapper<XingchengguihuaEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = xingchengguihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xingchengguihua), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XingchengguihuaEntity xingchengguihua){
       	EntityWrapper<XingchengguihuaEntity> ew = new EntityWrapper<XingchengguihuaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xingchengguihua, "xingchengguihua"));
        return R.ok().put("data", xingchengguihuaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XingchengguihuaEntity xingchengguihua){
        EntityWrapper< XingchengguihuaEntity> ew = new EntityWrapper< XingchengguihuaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xingchengguihua, "xingchengguihua"));
		XingchengguihuaView xingchengguihuaView =  xingchengguihuaService.selectView(ew);
		return R.ok("查询行程规划成功").put("data", xingchengguihuaView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XingchengguihuaEntity xingchengguihua = xingchengguihuaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xingchengguihua,deSens);
        return R.ok().put("data", xingchengguihua);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XingchengguihuaEntity xingchengguihua = xingchengguihuaService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(xingchengguihua,deSens);
        return R.ok().put("data", xingchengguihua);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        XingchengguihuaEntity xingchengguihua = xingchengguihuaService.selectById(id);
        if(type.equals("1")) {
        	xingchengguihua.setThumbsupnum(xingchengguihua.getThumbsupnum()+1);
        } else {
        	xingchengguihua.setCrazilynum(xingchengguihua.getCrazilynum()+1);
        }
        xingchengguihuaService.updateById(xingchengguihua);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增行程规划")
    public R save(@RequestBody XingchengguihuaEntity xingchengguihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xingchengguihua);
        xingchengguihuaService.insert(xingchengguihua);
        return R.ok().put("data",xingchengguihua.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增行程规划")
    @RequestMapping("/add")
    public R add(@RequestBody XingchengguihuaEntity xingchengguihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xingchengguihua);
        xingchengguihuaService.insert(xingchengguihua);
        return R.ok().put("data",xingchengguihua.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改行程规划")
    public R update(@RequestBody XingchengguihuaEntity xingchengguihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xingchengguihua);
        //全部更新
        xingchengguihuaService.updateById(xingchengguihua);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除行程规划")
    public R delete(@RequestBody Long[] ids){
        xingchengguihuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
