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


import com.dao.DiscusschaoshanjingdianDao;
import com.entity.DiscusschaoshanjingdianEntity;
import com.service.DiscusschaoshanjingdianService;
import com.entity.vo.DiscusschaoshanjingdianVO;
import com.entity.view.DiscusschaoshanjingdianView;

@Service("discusschaoshanjingdianService")
public class DiscusschaoshanjingdianServiceImpl extends ServiceImpl<DiscusschaoshanjingdianDao, DiscusschaoshanjingdianEntity> implements DiscusschaoshanjingdianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusschaoshanjingdianEntity> page = this.selectPage(
                new Query<DiscusschaoshanjingdianEntity>(params).getPage(),
                new EntityWrapper<DiscusschaoshanjingdianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusschaoshanjingdianEntity> wrapper) {
		  Page<DiscusschaoshanjingdianView> page =new Query<DiscusschaoshanjingdianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusschaoshanjingdianVO> selectListVO(Wrapper<DiscusschaoshanjingdianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusschaoshanjingdianVO selectVO(Wrapper<DiscusschaoshanjingdianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusschaoshanjingdianView> selectListView(Wrapper<DiscusschaoshanjingdianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusschaoshanjingdianView selectView(Wrapper<DiscusschaoshanjingdianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
