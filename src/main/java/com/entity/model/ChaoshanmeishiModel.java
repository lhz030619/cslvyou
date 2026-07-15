package com.entity.model;

import com.entity.ChaoshanmeishiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 潮汕美食
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
public class ChaoshanmeishiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
				
	
	/**
	 * 设置：美食分类
	 */
	 
	public void setMeishifenlei(String meishifenlei) {
		this.meishifenlei = meishifenlei;
	}
	
	/**
	 * 获取：美食分类
	 */
	public String getMeishifenlei() {
		return meishifenlei;
	}
				
	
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
	 * 设置：口味特色
	 */
	 
	public void setKouweitese(String kouweitese) {
		this.kouweitese = kouweitese;
	}
	
	/**
	 * 获取：口味特色
	 */
	public String getKouweitese() {
		return kouweitese;
	}
				
	
	/**
	 * 设置：价格
	 */
	 
	public void setJiage(String jiage) {
		this.jiage = jiage;
	}
	
	/**
	 * 获取：价格
	 */
	public String getJiage() {
		return jiage;
	}
				
	
	/**
	 * 设置：推荐地点
	 */
	 
	public void setTuijiandidian(String tuijiandidian) {
		this.tuijiandidian = tuijiandidian;
	}
	
	/**
	 * 获取：推荐地点
	 */
	public String getTuijiandidian() {
		return tuijiandidian;
	}
				
	
	/**
	 * 设置：口感
	 */
	 
	public void setKougan(String kougan) {
		this.kougan = kougan;
	}
	
	/**
	 * 获取：口感
	 */
	public String getKougan() {
		return kougan;
	}
				
	
	/**
	 * 设置：主要食材
	 */
	 
	public void setZhuyaoshicai(String zhuyaoshicai) {
		this.zhuyaoshicai = zhuyaoshicai;
	}
	
	/**
	 * 获取：主要食材
	 */
	public String getZhuyaoshicai() {
		return zhuyaoshicai;
	}
				
	
	/**
	 * 设置：美食简介
	 */
	 
	public void setMeishijianjie(String meishijianjie) {
		this.meishijianjie = meishijianjie;
	}
	
	/**
	 * 获取：美食简介
	 */
	public String getMeishijianjie() {
		return meishijianjie;
	}
				
	
	/**
	 * 设置：美食详情
	 */
	 
	public void setMeishixiangqing(String meishixiangqing) {
		this.meishixiangqing = meishixiangqing;
	}
	
	/**
	 * 获取：美食详情
	 */
	public String getMeishixiangqing() {
		return meishixiangqing;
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
	 * 设置：最近点击时间
	 */
	 
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
				
	
	/**
	 * 设置：点击次数
	 */
	 
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：评分
	 */
	 
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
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
