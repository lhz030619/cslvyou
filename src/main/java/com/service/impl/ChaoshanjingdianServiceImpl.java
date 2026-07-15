package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ChaoshanjingdianDao;
import com.entity.ChaoshanjingdianEntity;
import com.service.ChaoshanjingdianService;
import com.entity.vo.ChaoshanjingdianVO;
import com.entity.view.ChaoshanjingdianView;

@Service("chaoshanjingdianService")
public class ChaoshanjingdianServiceImpl extends ServiceImpl<ChaoshanjingdianDao, ChaoshanjingdianEntity> implements ChaoshanjingdianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChaoshanjingdianEntity> page = this.selectPage(
                new Query<ChaoshanjingdianEntity>(params).getPage(),
                new EntityWrapper<ChaoshanjingdianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChaoshanjingdianEntity> wrapper) {
		  Page<ChaoshanjingdianView> page =new Query<ChaoshanjingdianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChaoshanjingdianVO> selectListVO(Wrapper<ChaoshanjingdianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChaoshanjingdianVO selectVO(Wrapper<ChaoshanjingdianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChaoshanjingdianView> selectListView(Wrapper<ChaoshanjingdianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChaoshanjingdianView selectView(Wrapper<ChaoshanjingdianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ChaoshanjingdianEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ChaoshanjingdianEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ChaoshanjingdianEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
