package com.entity.view;

import com.entity.KefangleixingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 客房类型
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
@TableName("kefangleixing")
public class KefangleixingView  extends KefangleixingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public KefangleixingView(){
	}
 
 	public KefangleixingView(KefangleixingEntity kefangleixingEntity){
 	try {
			BeanUtils.copyProperties(this, kefangleixingEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
