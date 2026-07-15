export default {
	baseUrl: 'http://localhost:8080/springboot160y9l2p/',
	name: '/springboot160y9l2p',
	indexNav: [
		// chaoshanmeishi
		{
			name: '潮汕美食',
			url: '/index/chaoshanmeishi',
		},
		// chaoshanjingdian
		{
			name: '潮汕景点',
			url: '/index/chaoshanjingdian',
		},
		// jiudiankefang
		{
			name: '酒店客房',
			url: '/index/jiudiankefang',
		},
		// xingchengguihua
		{
			name: '行程规划',
			url: '/index/xingchengguihua',
		},
		// news
		{
			name: '公告栏',
			url: '/index/news',
		},
		// forum
		{
			name: '交流论坛',
			url: '/index/forum',
		},
		// {
		// 	name: '公告栏',
		// 	url: '/index/news'
		// },
		// {
		// 	name: '交流论坛',
		// 	url: '/index/forum'
		// }, 
	],
	cateList: [
		{
			name: '潮汕美食',
			refTable: 'meishifenlei',
			refColumn: 'meishifenlei',
		},
		{
			name: '潮汕景点',
			refTable: 'jingdianleixing',
			refColumn: 'jingdianleixing',
		},
		{
			name: '酒店客房',
			refTable: 'kefangleixing',
			refColumn: 'kefangleixing',
		},
	],
	payList: [
	],
}
