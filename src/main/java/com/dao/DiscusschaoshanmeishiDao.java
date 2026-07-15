package com.dao;

import com.entity.DiscusschaoshanmeishiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusschaoshanmeishiVO;
import com.entity.view.DiscusschaoshanmeishiView;


/**
 * 潮汕美食评论
 * 
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
public interface DiscusschaoshanmeishiDao extends BaseMapper<DiscusschaoshanmeishiEntity> {
	
	List<DiscusschaoshanmeishiVO> selectListVO(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);
	
	DiscusschaoshanmeishiVO selectVO(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);
	
	List<DiscusschaoshanmeishiView> selectListView(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);

	List<DiscusschaoshanmeishiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);

	
	DiscusschaoshanmeishiView selectView(@Param("ew") Wrapper<DiscusschaoshanmeishiEntity> wrapper);
	

}
