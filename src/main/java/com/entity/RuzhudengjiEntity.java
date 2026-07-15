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
 * 入住登记
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("ruzhudengji")
@Data
public class RuzhudengjiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public RuzhudengjiEntity() {
		
	}
	
	public RuzhudengjiEntity(T t) {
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
	 * 预定编号
	 */
	private String yudingbianhao;
	
	/**
	 * 酒店名称
	 */
	private String jiudianmingcheng;
	
	/**
	 * 客房类型
	 */
	private String kefangleixing;
	
	/**
	 * 客房图片
	 */
	private String kefangtupian;
	
	/**
	 * 用户账号
	 */
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
	private String yonghuxingming;
	
	/**
	 * 登记时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
	private Date dengjishijian;
	
	/**
	 * 登记详情
	 */
	private String dengjixiangqing;
	
	/**
	 * 商家账号
	 */
	private String shangjiazhanghao;
	
	/**
	 * 商家名称
	 */
	private String shangjiamingcheng;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
