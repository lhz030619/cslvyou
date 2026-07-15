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


import com.dao.DiscusschaoshanmeishiDao;
import com.entity.DiscusschaoshanmeishiEntity;
import com.service.DiscusschaoshanmeishiService;
import com.entity.vo.DiscusschaoshanmeishiVO;
import com.entity.view.DiscusschaoshanmeishiView;

@Service("discusschaoshanmeishiService")
public class DiscusschaoshanmeishiServiceImpl extends ServiceImpl<DiscusschaoshanmeishiDao, DiscusschaoshanmeishiEntity> implements DiscusschaoshanmeishiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusschaoshanmeishiEntity> page = this.selectPage(
                new Query<DiscusschaoshanmeishiEntity>(params).getPage(),
                new EntityWrapper<DiscusschaoshanmeishiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusschaoshanmeishiEntity> wrapper) {
		  Page<DiscusschaoshanmeishiView> page =new Query<DiscusschaoshanmeishiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscusschaoshanmeishiVO> selectListVO(Wrapper<DiscusschaoshanmeishiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusschaoshanmeishiVO selectVO(Wrapper<DiscusschaoshanmeishiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusschaoshanmeishiView> selectListView(Wrapper<DiscusschaoshanmeishiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusschaoshanmeishiView selectView(Wrapper<DiscusschaoshanmeishiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
