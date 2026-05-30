export default {
	baseUrl: 'http://localhost:8080/springbooth8zy2j87/',
	name: '/springbooth8zy2j87',
	indexNav: [
		{
			name: '动物中心',
			url: '/index/dongwuzhongxin',
		},
		{
			name: '救助活动',
			url: '/index/jiuzhuhuodong',
		},
		{
			name: '交流论坛',
			url: '/index/forum'
		}, 
		{
			name: '系统公告',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '动物中心',
			refTable: 'chongwufenlei',
			refColumn: 'chongwufenlei',
		},
		{
			name: '交流论坛',
			refTable: 'forumtype',
			refColumn: 'typename',
		},
		{
			name: '系统公告',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
