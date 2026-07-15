package com.entity.view;

import com.entity.ChaoshanmeishiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 潮汕美食
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
@TableName("chaoshanmeishi")
public class ChaoshanmeishiView  extends ChaoshanmeishiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChaoshanmeishiView(){
	}
 
 	public ChaoshanmeishiView(ChaoshanmeishiEntity chaoshanmeishiEntity){
 	try {
			BeanUtils.copyProperties(this, chaoshanmeishiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
