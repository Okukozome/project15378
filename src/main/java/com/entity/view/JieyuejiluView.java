package com.entity.view;

import com.entity.JieyuejiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 借阅记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-03-09 08:51:14
 */
@TableName("jieyuejilu")
public class JieyuejiluView  extends JieyuejiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JieyuejiluView(){
	}
 
 	public JieyuejiluView(JieyuejiluEntity jieyuejiluEntity){
 	try {
			BeanUtils.copyProperties(this, jieyuejiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
