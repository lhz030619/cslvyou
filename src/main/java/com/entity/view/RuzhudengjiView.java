package com.entity.view;

import com.entity.RuzhudengjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 入住登记
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("ruzhudengji")
public class RuzhudengjiView  extends RuzhudengjiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public RuzhudengjiView(){
	}
 
 	public RuzhudengjiView(RuzhudengjiEntity ruzhudengjiEntity){
 	try {
			BeanUtils.copyProperties(this, ruzhudengjiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
