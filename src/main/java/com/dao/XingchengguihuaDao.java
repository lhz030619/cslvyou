package com.dao;

import com.entity.XingchengguihuaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XingchengguihuaVO;
import com.entity.view.XingchengguihuaView;


/**
 * 行程规划
 * 
 * @author 
 * @email 
 * @date 2026-04-25 15:44:07
 */
public interface XingchengguihuaDao extends BaseMapper<XingchengguihuaEntity> {
	
	List<XingchengguihuaVO> selectListVO(@Param("ew") Wrapper<XingchengguihuaEntity> wrapper);
	
	XingchengguihuaVO selectVO(@Param("ew") Wrapper<XingchengguihuaEntity> wrapper);
	
	List<XingchengguihuaView> selectListView(@Param("ew") Wrapper<XingchengguihuaEntity> wrapper);

	List<XingchengguihuaView> selectListView(Pagination page,@Param("ew") Wrapper<XingchengguihuaEntity> wrapper);

	
	XingchengguihuaView selectView(@Param("ew") Wrapper<XingchengguihuaEntity> wrapper);
	

}
