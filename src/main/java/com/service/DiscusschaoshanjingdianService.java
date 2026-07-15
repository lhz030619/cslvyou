package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusschaoshanjingdianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusschaoshanjingdianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusschaoshanjingdianView;


/**
 * 潮汕景点评论
 *
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
public interface DiscusschaoshanjingdianService extends IService<DiscusschaoshanjingdianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusschaoshanjingdianVO> selectListVO(Wrapper<DiscusschaoshanjingdianEntity> wrapper);
   	
   	DiscusschaoshanjingdianVO selectVO(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);
   	
   	List<DiscusschaoshanjingdianView> selectListView(Wrapper<DiscusschaoshanjingdianEntity> wrapper);
   	
   	DiscusschaoshanjingdianView selectView(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusschaoshanjingdianEntity> wrapper);

   	

}

