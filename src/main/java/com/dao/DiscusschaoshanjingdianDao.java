package com.dao;

import com.entity.DiscusschaoshanjingdianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusschaoshanjingdianVO;
import com.entity.view.DiscusschaoshanjingdianView;


/**
 * 潮汕景点评论
 * 
 * @author 
 * @email 
 * @date 2026-04-25 15:44:09
 */
public interface DiscusschaoshanjingdianDao extends BaseMapper<DiscusschaoshanjingdianEntity> {
	
	List<DiscusschaoshanjingdianVO> selectListVO(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);
	
	DiscusschaoshanjingdianVO selectVO(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);
	
	List<DiscusschaoshanjingdianView> selectListView(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);

	List<DiscusschaoshanjingdianView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);

	
	DiscusschaoshanjingdianView selectView(@Param("ew") Wrapper<DiscusschaoshanjingdianEntity> wrapper);
	

}
