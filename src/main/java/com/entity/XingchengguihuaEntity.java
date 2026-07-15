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
 * 行程规划
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("xingchengguihua")
@Data
public class XingchengguihuaEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XingchengguihuaEntity() {
		
	}
	
	public XingchengguihuaEntity(T t) {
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
	 * 行程名称
	 */
	private String xingchengmingcheng;
	
	/**
	 * 图片
	 */
	private String tupian;
	
	/**
	 * 分享账号
	 */
	private String yonghuzhanghao;
	
	/**
	 * 途径美食
	 */
	private String tujingmeishi;
	
	/**
	 * 必玩景点
	 */
	private String biwanjingdian;
	
	/**
	 * 注意事项
	 */
	private String zhuyishixiang;
	
	/**
	 * 行程规划
	 */
	private String xingchengguihua;
	
	/**
	 * 旅游攻略
	 */
	private String lvyougonglve;
	
	/**
	 * 赞
	 */
	private Integer thumbsupnum;
	
	/**
	 * 踩
	 */
	private Integer crazilynum;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
