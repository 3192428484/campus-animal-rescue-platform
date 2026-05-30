package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.JiuzhuhuodongEntity;
import com.entity.view.JiuzhuhuodongView;

import com.service.JiuzhuhuodongService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 救助活动
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
@RestController
@RequestMapping("/jiuzhuhuodong")
public class JiuzhuhuodongController {
    @Autowired
    private JiuzhuhuodongService jiuzhuhuodongService;

    @Autowired
    private StoreupService storeupService;





    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiuzhuhuodongEntity jiuzhuhuodong,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiuzhuhuodongEntity> ew = new EntityWrapper<JiuzhuhuodongEntity>();


        //查询结果
		PageUtils page = jiuzhuhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuhuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiuzhuhuodongEntity jiuzhuhuodong, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<JiuzhuhuodongEntity> ew = new EntityWrapper<JiuzhuhuodongEntity>();

        //查询结果
		PageUtils page = jiuzhuhuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuhuodong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiuzhuhuodongEntity jiuzhuhuodong){
       	EntityWrapper<JiuzhuhuodongEntity> ew = new EntityWrapper<JiuzhuhuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiuzhuhuodong, "jiuzhuhuodong")); 
        return R.ok().put("data", jiuzhuhuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiuzhuhuodongEntity jiuzhuhuodong){
        EntityWrapper< JiuzhuhuodongEntity> ew = new EntityWrapper< JiuzhuhuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiuzhuhuodong, "jiuzhuhuodong")); 
		JiuzhuhuodongView jiuzhuhuodongView =  jiuzhuhuodongService.selectView(ew);
		return R.ok("查询救助活动成功").put("data", jiuzhuhuodongView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiuzhuhuodongEntity jiuzhuhuodong = jiuzhuhuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuhuodong,deSens);
        return R.ok().put("data", jiuzhuhuodong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiuzhuhuodongEntity jiuzhuhuodong = jiuzhuhuodongService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuhuodong,deSens);
        return R.ok().put("data", jiuzhuhuodong);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiuzhuhuodongEntity jiuzhuhuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuhuodong);
        jiuzhuhuodongService.insert(jiuzhuhuodong);
        return R.ok().put("data",jiuzhuhuodong.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiuzhuhuodongEntity jiuzhuhuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuhuodong);
        jiuzhuhuodongService.insert(jiuzhuhuodong);
        return R.ok().put("data",jiuzhuhuodong.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiuzhuhuodongEntity jiuzhuhuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuhuodong);
        //全部更新
        jiuzhuhuodongService.updateById(jiuzhuhuodong);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiuzhuhuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
