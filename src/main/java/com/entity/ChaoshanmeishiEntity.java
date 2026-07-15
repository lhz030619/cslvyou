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
 * 潮汕美食
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
@TableName("chaoshanmeishi")
@Data
public class ChaoshanmeishiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChaoshanmeishiEntity() {
		
	}
	
	public ChaoshanmeishiEntity(T t) {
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
	 * 美食名称
	 */
	private String meishimingcheng;
	
	/**
	 * 美食分类
	 */
	private String meishifenlei;
	
	/**
	 * 图片
	 */
	private String tupian;
	
	/**
	 * 口味特色
	 */
	private String kouweitese;
	
	/**
	 * 价格
	 */
	private String jiage;
	
	/**
	 * 推荐地点
	 */
	private String tuijiandidian;
	
	/**
	 * 口感
	 */
	private String kougan;
	
	/**
	 * 主要食材
	 */
	private String zhuyaoshicai;
	
	/**
	 * 美食简介
	 */
	private String meishijianjie;
	
	/**
	 * 美食详情
	 */
	private String meishixiangqing;
	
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
