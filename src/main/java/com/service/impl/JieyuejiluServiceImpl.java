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


import com.dao.JieyuejiluDao;
import com.entity.JieyuejiluEntity;
import com.service.JieyuejiluService;
import com.entity.vo.JieyuejiluVO;
import com.entity.view.JieyuejiluView;

@Service("jieyuejiluService")
public class JieyuejiluServiceImpl extends ServiceImpl<JieyuejiluDao, JieyuejiluEntity> implements JieyuejiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JieyuejiluEntity> page = this.selectPage(
                new Query<JieyuejiluEntity>(params).getPage(),
                new EntityWrapper<JieyuejiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JieyuejiluEntity> wrapper) {
		  Page<JieyuejiluView> page =new Query<JieyuejiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<JieyuejiluVO> selectListVO(Wrapper<JieyuejiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JieyuejiluVO selectVO(Wrapper<JieyuejiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JieyuejiluView> selectListView(Wrapper<JieyuejiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JieyuejiluView selectView(Wrapper<JieyuejiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
