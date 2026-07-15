package com.dao;

import com.entity.ChaoshanjingdianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChaoshanjingdianVO;
import com.entity.view.ChaoshanjingdianView;


/**
 * 潮汕景点
 * 
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
public interface ChaoshanjingdianDao extends BaseMapper<ChaoshanjingdianEntity> {
	
	List<ChaoshanjingdianVO> selectListVO(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);
	
	ChaoshanjingdianVO selectVO(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);
	
	List<ChaoshanjingdianView> selectListView(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);

	List<ChaoshanjingdianView> selectListView(Pagination page,@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);

	
	ChaoshanjingdianView selectView(@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanjingdianEntity> wrapper);



}
