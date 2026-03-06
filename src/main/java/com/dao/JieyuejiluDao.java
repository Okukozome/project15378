package com.dao;

import com.entity.JieyuejiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JieyuejiluVO;
import com.entity.view.JieyuejiluView;


/**
 * 借阅记录
 * 
 * @author 
 * @email 
 * @date 2023-03-09 08:51:14
 */
public interface JieyuejiluDao extends BaseMapper<JieyuejiluEntity> {
	
	List<JieyuejiluVO> selectListVO(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
	
	JieyuejiluVO selectVO(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
	
	List<JieyuejiluView> selectListView(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);

	List<JieyuejiluView> selectListView(Pagination page,@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
	
	JieyuejiluView selectView(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
	

}
