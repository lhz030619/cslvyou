package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import org.springframework.beans.BeanUtils;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 潮汕景点
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
@TableName("chaoshanjingdian")
@Data
public class ChaoshanjingdianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChaoshanjingdianEntity() {
		
	}
	
	public ChaoshanjingdianEntity(T t) {
		try {
			BeanUtils.copyProperties(t, this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 景点名称
	 */
	private String jingdianmingcheng;
	
	/**
	 * 景点图片
	 */
	private String jingdiantupian;
	
	/**
	 * 景点类型
	 */
	private String jingdianleixing;
	
	/**
	 * 景点地址
	 */
	private String jingdiandizhi;
	
	/**
	 * 门票价格
	 */
	private Double menpiaojiage;
	
	/**
	 * 数量
	 */
	private Integer shuliang;
	
	/**
	 * 景点视频
	 */
	private String jingdianshipin;
	
	/**
	 * 景点特色
	 */
	private String jingdiantese;
	
	/**
	 * 简介
	 */
	private String jianjie;
	
	/**
	 * 景点详情
	 */
	private String jingdianxiangqing;
	
	/**
	 * 是否上架
	 */
	private Integer onshelves;
	
	/**
	 * 商家账号
	 */
	private String shangjiazhanghao;
	
	/**
	 * 商家名称
	 */
	private String shangjiamingcheng;
	
	/**
	 * 赞
	 */
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
	private Integer crazilynum;
	
	/**
	 * 最近点击时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date clicktime;
	
	/**
	 * 点击次数
	 */
	private Integer clicknum;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 评分
	 */
	private Double totalscore;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
