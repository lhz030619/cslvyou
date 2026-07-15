package com.entity.view;

import com.entity.DiscusschaoshanjingdianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 潮汕景点评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
@TableName("discusschaoshanjingdian")
public class DiscusschaoshanjingdianView  extends DiscusschaoshanjingdianEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusschaoshanjingdianView(){
	}
 
 	public DiscusschaoshanjingdianView(DiscusschaoshanjingdianEntity discusschaoshanjingdianEntity){
 	try {
			BeanUtils.copyProperties(this, discusschaoshanjingdianEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
