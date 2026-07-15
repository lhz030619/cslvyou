package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChaoshanjingdianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChaoshanjingdianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChaoshanjingdianView;


/**
 * 潮汕景点
 *
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
public interface ChaoshanjingdianService extends IService<ChaoshanjingdianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChaoshanjingdianVO> selectListVO(Wrapper<ChaoshanjingdianEntity> wrapper);
   	
   	ChaoshanjingdianVO selectVO(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);
   	
   	List<ChaoshanjingdianView> selectListView(Wrapper<ChaoshanjingdianEntity> wrapper);
   	
   	ChaoshanjingdianView selectView(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChaoshanjingdianEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ChaoshanjingdianEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ChaoshanjingdianEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ChaoshanjingdianEntity> wrapper);



}

