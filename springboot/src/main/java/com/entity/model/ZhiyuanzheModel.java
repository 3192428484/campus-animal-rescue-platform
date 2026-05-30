package com.entity.model;

import com.entity.ZhiyuanzheEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 志愿者
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
public class ZhiyuanzheModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 性别
	 */
	
	private String xingbie;
		
	/**
	 * 电话
	 */
	
	private String dianhua;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
		
	/**
	 * 志愿积分
	 */
	
	private String zhiyuanjifen;
		
	/**
	 * 志愿记录
	 */
	
	private String zhiyuanjilu;
				
	
	/**
	 * 设置：性别
	 */
	 
	public void setXingbie(String xingbie) {
		this.xingbie = xingbie;
	}
	
	/**
	 * 获取：性别
	 */
	public String getXingbie() {
		return xingbie;
	}
				
	
	/**
	 * 设置：电话
	 */
	 
	public void setDianhua(String dianhua) {
		this.dianhua = dianhua;
	}
	
	/**
	 * 获取：电话
	 */
	public String getDianhua() {
		return dianhua;
	}
				
	
	/**
	 * 设置：头像
	 */
	 
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
	}
				
	
	/**
	 * 设置：志愿积分
	 */
	 
	public void setZhiyuanjifen(String zhiyuanjifen) {
		this.zhiyuanjifen = zhiyuanjifen;
	}
	
	/**
	 * 获取：志愿积分
	 */
	public String getZhiyuanjifen() {
		return zhiyuanjifen;
	}
				
	
	/**
	 * 设置：志愿记录
	 */
	 
	public void setZhiyuanjilu(String zhiyuanjilu) {
		this.zhiyuanjilu = zhiyuanjilu;
	}
	
	/**
	 * 获取：志愿记录
	 */
	public String getZhiyuanjilu() {
		return zhiyuanjilu;
	}
			
}
