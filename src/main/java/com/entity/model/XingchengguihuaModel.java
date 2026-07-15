package com.entity.model;

import com.entity.XingchengguihuaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 行程规划
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
public class XingchengguihuaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
				
	
	/**
	 * 设置：分享账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：分享账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：途径美食
	 */
	 
	public void setTujingmeishi(String tujingmeishi) {
		this.tujingmeishi = tujingmeishi;
	}
	
	/**
	 * 获取：途径美食
	 */
	public String getTujingmeishi() {
		return tujingmeishi;
	}
				
	
	/**
	 * 设置：必玩景点
	 */
	 
	public void setBiwanjingdian(String biwanjingdian) {
		this.biwanjingdian = biwanjingdian;
	}
	
	/**
	 * 获取：必玩景点
	 */
	public String getBiwanjingdian() {
		return biwanjingdian;
	}
				
	
	/**
	 * 设置：注意事项
	 */
	 
	public void setZhuyishixiang(String zhuyishixiang) {
		this.zhuyishixiang = zhuyishixiang;
	}
	
	/**
	 * 获取：注意事项
	 */
	public String getZhuyishixiang() {
		return zhuyishixiang;
	}
				
	
	/**
	 * 设置：行程规划
	 */
	 
	public void setXingchengguihua(String xingchengguihua) {
		this.xingchengguihua = xingchengguihua;
	}
	
	/**
	 * 获取：行程规划
	 */
	public String getXingchengguihua() {
		return xingchengguihua;
	}
				
	
	/**
	 * 设置：旅游攻略
	 */
	 
	public void setLvyougonglve(String lvyougonglve) {
		this.lvyougonglve = lvyougonglve;
	}
	
	/**
	 * 获取：旅游攻略
	 */
	public String getLvyougonglve() {
		return lvyougonglve;
	}
				
	
	/**
	 * 设置：赞
	 */
	 
	public void setThumbsupnum(Integer thumbsupnum) {
		this.thumbsupnum = thumbsupnum;
	}
	
	/**
	 * 获取：赞
	 */
	public Integer getThumbsupnum() {
		return thumbsupnum;
	}
				
	
	/**
	 * 设置：踩
	 */
	 
	public void setCrazilynum(Integer crazilynum) {
		this.crazilynum = crazilynum;
	}
	
	/**
	 * 获取：踩
	 */
	public Integer getCrazilynum() {
		return crazilynum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
