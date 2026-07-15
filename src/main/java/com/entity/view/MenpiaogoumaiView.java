package com.entity.view;

import com.entity.MenpiaogoumaiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 门票购买
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("menpiaogoumai")
public class MenpiaogoumaiView  extends MenpiaogoumaiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public MenpiaogoumaiView(){
	}
 
 	public MenpiaogoumaiView(MenpiaogoumaiEntity menpiaogoumaiEntity){
 	try {
			BeanUtils.copyProperties(this, menpiaogoumaiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
