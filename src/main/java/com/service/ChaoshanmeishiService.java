package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChaoshanmeishiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChaoshanmeishiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChaoshanmeishiView;


/**
 * 潮汕美食
 *
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
public interface ChaoshanmeishiService extends IService<ChaoshanmeishiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChaoshanmeishiVO> selectListVO(Wrapper<ChaoshanmeishiEntity> wrapper);
   	
   	ChaoshanmeishiVO selectVO(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);
   	
   	List<ChaoshanmeishiView> selectListView(Wrapper<ChaoshanmeishiEntity> wrapper);
   	
   	ChaoshanmeishiView selectView(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChaoshanmeishiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ChaoshanmeishiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ChaoshanmeishiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ChaoshanmeishiEntity> wrapper);



}

