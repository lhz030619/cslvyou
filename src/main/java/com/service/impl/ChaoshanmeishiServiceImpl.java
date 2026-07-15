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


import com.dao.ChaoshanmeishiDao;
import com.entity.ChaoshanmeishiEntity;
import com.service.ChaoshanmeishiService;
import com.entity.vo.ChaoshanmeishiVO;
import com.entity.view.ChaoshanmeishiView;

@Service("chaoshanmeishiService")
public class ChaoshanmeishiServiceImpl extends ServiceImpl<ChaoshanmeishiDao, ChaoshanmeishiEntity> implements ChaoshanmeishiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChaoshanmeishiEntity> page = this.selectPage(
                new Query<ChaoshanmeishiEntity>(params).getPage(),
                new EntityWrapper<ChaoshanmeishiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChaoshanmeishiEntity> wrapper) {
		  Page<ChaoshanmeishiView> page =new Query<ChaoshanmeishiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ChaoshanmeishiVO> selectListVO(Wrapper<ChaoshanmeishiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChaoshanmeishiVO selectVO(Wrapper<ChaoshanmeishiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChaoshanmeishiView> selectListView(Wrapper<ChaoshanmeishiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChaoshanmeishiView selectView(Wrapper<ChaoshanmeishiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ChaoshanmeishiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ChaoshanmeishiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ChaoshanmeishiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
