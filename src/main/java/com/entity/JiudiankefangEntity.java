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
 * 酒店客房
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("jiudiankefang")
@Data
public class JiudiankefangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiudiankefangEntity() {
		
	}
	
	public JiudiankefangEntity(T t) {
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
	 * 客房价格
	 */
	private Double kefangjiage;
	
	/**
	 * 酒店地址
	 */
	private String jiudiandizhi;
	
	/**
	 * 客房设施
	 */
	private String kefangsheshi;
	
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
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}
