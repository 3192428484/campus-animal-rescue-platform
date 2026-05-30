import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import chongwufenleiList from '../pages/chongwufenlei/list'
import chongwufenleiDetail from '../pages/chongwufenlei/detail'
import chongwufenleiAdd from '../pages/chongwufenlei/add'
import dongwuzhongxinList from '../pages/dongwuzhongxin/list'
import dongwuzhongxinDetail from '../pages/dongwuzhongxin/detail'
import dongwuzhongxinAdd from '../pages/dongwuzhongxin/add'
import chongwulingyangList from '../pages/chongwulingyang/list'
import chongwulingyangDetail from '../pages/chongwulingyang/detail'
import chongwulingyangAdd from '../pages/chongwulingyang/add'
import jiuzhuhuodongList from '../pages/jiuzhuhuodong/list'
import jiuzhuhuodongDetail from '../pages/jiuzhuhuodong/detail'
import jiuzhuhuodongAdd from '../pages/jiuzhuhuodong/add'
import huodongbaomingList from '../pages/huodongbaoming/list'
import huodongbaomingDetail from '../pages/huodongbaoming/detail'
import huodongbaomingAdd from '../pages/huodongbaoming/add'
import zhiyuanzheList from '../pages/zhiyuanzhe/list'
import zhiyuanzheDetail from '../pages/zhiyuanzhe/detail'
import zhiyuanzheAdd from '../pages/zhiyuanzhe/add'
import forumtypeList from '../pages/forumtype/list'
import forumtypeDetail from '../pages/forumtype/detail'
import forumtypeAdd from '../pages/forumtype/add'
import forumreportList from '../pages/forumreport/list'
import forumreportDetail from '../pages/forumreport/detail'
import forumreportAdd from '../pages/forumreport/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import discussdongwuzhongxinList from '../pages/discussdongwuzhongxin/list'
import discussdongwuzhongxinDetail from '../pages/discussdongwuzhongxin/detail'
import discussdongwuzhongxinAdd from '../pages/discussdongwuzhongxin/add'
import discussjiuzhuhuodongList from '../pages/discussjiuzhuhuodong/list'
import discussjiuzhuhuodongDetail from '../pages/discussjiuzhuhuodong/detail'
import discussjiuzhuhuodongAdd from '../pages/discussjiuzhuhuodong/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'chongwufenlei',
					component: chongwufenleiList
				},
				{
					path: 'chongwufenleiDetail',
					component: chongwufenleiDetail
				},
				{
					path: 'chongwufenleiAdd',
					component: chongwufenleiAdd
				},
				{
					path: 'dongwuzhongxin',
					component: dongwuzhongxinList
				},
				{
					path: 'dongwuzhongxinDetail',
					component: dongwuzhongxinDetail
				},
				{
					path: 'dongwuzhongxinAdd',
					component: dongwuzhongxinAdd
				},
				{
					path: 'chongwulingyang',
					component: chongwulingyangList
				},
				{
					path: 'chongwulingyangDetail',
					component: chongwulingyangDetail
				},
				{
					path: 'chongwulingyangAdd',
					component: chongwulingyangAdd
				},
				{
					path: 'jiuzhuhuodong',
					component: jiuzhuhuodongList
				},
				{
					path: 'jiuzhuhuodongDetail',
					component: jiuzhuhuodongDetail
				},
				{
					path: 'jiuzhuhuodongAdd',
					component: jiuzhuhuodongAdd
				},
				{
					path: 'huodongbaoming',
					component: huodongbaomingList
				},
				{
					path: 'huodongbaomingDetail',
					component: huodongbaomingDetail
				},
				{
					path: 'huodongbaomingAdd',
					component: huodongbaomingAdd
				},
				{
					path: 'zhiyuanzhe',
					component: zhiyuanzheList
				},
				{
					path: 'zhiyuanzheDetail',
					component: zhiyuanzheDetail
				},
				{
					path: 'zhiyuanzheAdd',
					component: zhiyuanzheAdd
				},
				{
					path: 'forumtype',
					component: forumtypeList
				},
				{
					path: 'forumtypeDetail',
					component: forumtypeDetail
				},
				{
					path: 'forumtypeAdd',
					component: forumtypeAdd
				},
				{
					path: 'forumreport',
					component: forumreportList
				},
				{
					path: 'forumreportDetail',
					component: forumreportDetail
				},
				{
					path: 'forumreportAdd',
					component: forumreportAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'discussdongwuzhongxin',
					component: discussdongwuzhongxinList
				},
				{
					path: 'discussdongwuzhongxinDetail',
					component: discussdongwuzhongxinDetail
				},
				{
					path: 'discussdongwuzhongxinAdd',
					component: discussdongwuzhongxinAdd
				},
				{
					path: 'discussjiuzhuhuodong',
					component: discussjiuzhuhuodongList
				},
				{
					path: 'discussjiuzhuhuodongDetail',
					component: discussjiuzhuhuodongDetail
				},
				{
					path: 'discussjiuzhuhuodongAdd',
					component: discussjiuzhuhuodongAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
