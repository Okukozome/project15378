package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 借阅记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-03-09 08:51:14
 */
@TableName("jieyuejilu")
public class JieyuejiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JieyuejiluEntity() {
		
	}
	
	public JieyuejiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 借阅单号
	 */
					
	private String jieyuedanhao;
	
	/**
	 * 图书名称
	 */
					
	private String tushumingcheng;
	
	/**
	 * 图书封面
	 */
					
	private String tushufengmian;
	
	/**
	 * 图书分类
	 */
					
	private String tushufenlei;
	
	/**
	 * 借阅价格
	 */
					
	private String jieyuejiage;
	
	/**
	 * 图书数量
	 */
					
	private Integer alllimittimes;
	
	/**
	 * 借阅天数
	 */
					
	private Integer jieyuetianshu;
	
	/**
	 * 借阅金额
	 */
					
	private String jieyuejine;
	
	/**
	 * 图书归还
	 */
					
	private String tushuguihai;
	
	/**
	 * 借阅时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date jieyueshijian;
	
	/**
	 * 借阅备注
	 */
					
	private String jieyuebeizhu;
	
	/**
	 * 用户名
	 */
					
	private String yonghuming;
	
	/**
	 * 姓名
	 */
					
	private String xingming;
	
	/**
	 * 手机
	 */
					
	private String shouji;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;
	
	/**
	 * 是否支付
	 */
					
	private String ispay;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：借阅单号
	 */
	public void setJieyuedanhao(String jieyuedanhao) {
		this.jieyuedanhao = jieyuedanhao;
	}
	/**
	 * 获取：借阅单号
	 */
	public String getJieyuedanhao() {
		return jieyuedanhao;
	}
	/**
	 * 设置：图书名称
	 */
	public void setTushumingcheng(String tushumingcheng) {
		this.tushumingcheng = tushumingcheng;
	}
	/**
	 * 获取：图书名称
	 */
	public String getTushumingcheng() {
		return tushumingcheng;
	}
	/**
	 * 设置：图书封面
	 */
	public void setTushufengmian(String tushufengmian) {
		this.tushufengmian = tushufengmian;
	}
	/**
	 * 获取：图书封面
	 */
	public String getTushufengmian() {
		return tushufengmian;
	}
	/**
	 * 设置：图书分类
	 */
	public void setTushufenlei(String tushufenlei) {
		this.tushufenlei = tushufenlei;
	}
	/**
	 * 获取：图书分类
	 */
	public String getTushufenlei() {
		return tushufenlei;
	}
	/**
	 * 设置：借阅价格
	 */
	public void setJieyuejiage(String jieyuejiage) {
		this.jieyuejiage = jieyuejiage;
	}
	/**
	 * 获取：借阅价格
	 */
	public String getJieyuejiage() {
		return jieyuejiage;
	}
	/**
	 * 设置：图书数量
	 */
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	/**
	 * 获取：图书数量
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
	}
	/**
	 * 设置：借阅天数
	 */
	public void setJieyuetianshu(Integer jieyuetianshu) {
		this.jieyuetianshu = jieyuetianshu;
	}
	/**
	 * 获取：借阅天数
	 */
	public Integer getJieyuetianshu() {
		return jieyuetianshu;
	}
	/**
	 * 设置：借阅金额
	 */
	public void setJieyuejine(String jieyuejine) {
		this.jieyuejine = jieyuejine;
	}
	/**
	 * 获取：借阅金额
	 */
	public String getJieyuejine() {
		return jieyuejine;
	}
	/**
	 * 设置：图书归还
	 */
	public void setTushuguihai(String tushuguihai) {
		this.tushuguihai = tushuguihai;
	}
	/**
	 * 获取：图书归还
	 */
	public String getTushuguihai() {
		return tushuguihai;
	}
	/**
	 * 设置：借阅时间
	 */
	public void setJieyueshijian(Date jieyueshijian) {
		this.jieyueshijian = jieyueshijian;
	}
	/**
	 * 获取：借阅时间
	 */
	public Date getJieyueshijian() {
		return jieyueshijian;
	}
	/**
	 * 设置：借阅备注
	 */
	public void setJieyuebeizhu(String jieyuebeizhu) {
		this.jieyuebeizhu = jieyuebeizhu;
	}
	/**
	 * 获取：借阅备注
	 */
	public String getJieyuebeizhu() {
		return jieyuebeizhu;
	}
	/**
	 * 设置：用户名
	 */
	public void setYonghuming(String yonghuming) {
		this.yonghuming = yonghuming;
	}
	/**
	 * 获取：用户名
	 */
	public String getYonghuming() {
		return yonghuming;
	}
	/**
	 * 设置：姓名
	 */
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
	/**
	 * 设置：手机
	 */
	public void setShouji(String shouji) {
		this.shouji = shouji;
	}
	/**
	 * 获取：手机
	 */
	public String getShouji() {
		return shouji;
	}
	/**
	 * 设置：回复内容
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
	/**
	 * 设置：是否支付
	 */
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}
	/**
	 * 获取：是否支付
	 */
	public String getIspay() {
		return ispay;
	}

}
