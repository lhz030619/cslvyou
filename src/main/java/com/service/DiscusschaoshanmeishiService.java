package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusschaoshanmeishiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusschaoshanmeishiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusschaoshanmeishiView;


/**
 * 潮汕美食评论
 *
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
public interface DiscusschaoshanmeishiService extends IService<DiscusschaoshanmeishiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusschaoshanmeishiVO> selectListVO(Wrapper<DiscusschaoshanmeishiEntity> wrapper);
   	
   	DiscusschaoshanmeishiVO selectVO(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);
   	
   	List<DiscusschaoshanmeishiView> selectListView(Wrapper<DiscusschaoshanmeishiEntity> wrapper);
   	
   	DiscusschaoshanmeishiView selectView(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusschaoshanmeishiEntity> wrapper);

   	

}

