package com.dao;

import com.entity.ChaoshanmeishiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChaoshanmeishiVO;
import com.entity.view.ChaoshanmeishiView;


/**
 * 潮汕美食
 * 
 * @author 
 * @email 
 * @date 2026-04-25 15:44:06
 */
public interface ChaoshanmeishiDao extends BaseMapper<ChaoshanmeishiEntity> {
	
	List<ChaoshanmeishiVO> selectListVO(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);
	
	ChaoshanmeishiVO selectVO(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);
	
	List<ChaoshanmeishiView> selectListView(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);

	List<ChaoshanmeishiView> selectListView(Pagination page,@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);

	
	ChaoshanmeishiView selectView(@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChaoshanmeishiEntity> wrapper);



}
