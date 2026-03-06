package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JieyuejiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JieyuejiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JieyuejiluView;


/**
 * 借阅记录
 *
 * @author 
 * @email 
 * @date 2023-03-09 08:51:14
 */
public interface JieyuejiluService extends IService<JieyuejiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JieyuejiluVO> selectListVO(Wrapper<JieyuejiluEntity> wrapper);
   	
   	JieyuejiluVO selectVO(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
   	
   	List<JieyuejiluView> selectListView(Wrapper<JieyuejiluEntity> wrapper);
   	
   	JieyuejiluView selectView(@Param("ew") Wrapper<JieyuejiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JieyuejiluEntity> wrapper);
   	

}

