package com.entity.view;

import com.entity.DiscusschaoshanmeishiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 潮汕美食评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
@TableName("discusschaoshanmeishi")
public class DiscusschaoshanmeishiView  extends DiscusschaoshanmeishiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusschaoshanmeishiView(){
	}
 
 	public DiscusschaoshanmeishiView(DiscusschaoshanmeishiEntity discusschaoshanmeishiEntity){
 	try {
			BeanUtils.copyProperties(this, discusschaoshanmeishiEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
