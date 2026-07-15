package com.entity.view;

import com.entity.DiscussjiudiankefangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 酒店客房评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
@TableName("discussjiudiankefang")
public class DiscussjiudiankefangView  extends DiscussjiudiankefangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussjiudiankefangView(){
	}
 
 	public DiscussjiudiankefangView(DiscussjiudiankefangEntity discussjiudiankefangEntity){
 	try {
			BeanUtils.copyProperties(this, discussjiudiankefangEntity);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
