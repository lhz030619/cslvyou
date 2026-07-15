	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import shangjia from '@/views/modules/shangjia/list'
	import meishifenlei from '@/views/modules/meishifenlei/list'
	import chaoshanmeishi from '@/views/modules/chaoshanmeishi/list'
	import jingdianleixing from '@/views/modules/jingdianleixing/list'
	import chaoshanjingdian from '@/views/modules/chaoshanjingdian/list'
	import menpiaogoumai from '@/views/modules/menpiaogoumai/list'
	import kefangleixing from '@/views/modules/kefangleixing/list'
	import jiudiankefang from '@/views/modules/jiudiankefang/list'
	import kefangyuding from '@/views/modules/kefangyuding/list'
	import ruzhudengji from '@/views/modules/ruzhudengji/list'
	import xingchengguihua from '@/views/modules/xingchengguihua/list'
	import news from '@/views/modules/news/list'
	import forum from '@/views/modules/forum/list'
	import chat from '@/views/modules/chat/list'
	import syslog from '@/views/modules/syslog/list'
	import smsregistercode from '@/views/modules/smsregistercode/list'
	import users from '@/views/modules/users/list'
	import discusschaoshanmeishi from '@/views/modules/discusschaoshanmeishi/list'
	import discusschaoshanjingdian from '@/views/modules/discusschaoshanjingdian/list'
	import discussjiudiankefang from '@/views/modules/discussjiudiankefang/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/shangjia',
		name: '商家',
		component: shangjia
	}
	,{
		path: '/meishifenlei',
		name: '美食分类',
		component: meishifenlei
	}
	,{
		path: '/chaoshanmeishi',
		name: '潮汕美食',
		component: chaoshanmeishi
	}
	,{
		path: '/chaoshanmeishistat',
		name: '潮汕美食统计',
		component: chaoshanmeishi
	}
	,{
		path: '/jingdianleixing',
		name: '景点类型',
		component: jingdianleixing
	}
	,{
		path: '/chaoshanjingdian',
		name: '潮汕景点',
		component: chaoshanjingdian
	}
	,{
		path: '/chaoshanjingdianstat',
		name: '潮汕景点统计',
		component: chaoshanjingdian
	}
	,{
		path: '/menpiaogoumai',
		name: '门票购买',
		component: menpiaogoumai
	}
	,{
		path: '/kefangleixing',
		name: '客房类型',
		component: kefangleixing
	}
	,{
		path: '/jiudiankefang',
		name: '酒店客房',
		component: jiudiankefang
	}
	,{
		path: '/kefangyuding',
		name: '客房预定',
		component: kefangyuding
	}
	,{
		path: '/kefangyudingstat',
		name: '客房预定统计',
		component: kefangyuding
	}
	,{
		path: '/ruzhudengji',
		name: '入住登记',
		component: ruzhudengji
	}
	,{
		path: '/xingchengguihua',
		name: '行程规划',
		component: xingchengguihua
	}
	,{
		path: '/news',
		name: '公告栏',
		component: news
	}
	,{
		path: '/forum',
		name: '交流论坛',
		component: forum
	}
	,{
		path: '/chat',
		name: 'AI问答',
		component: chat
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/smsregistercode',
		name: '短信验证码',
		component: smsregistercode
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discusschaoshanmeishi',
		name: '潮汕美食评论',
		component: discusschaoshanmeishi
	}
	,{
		path: '/discusschaoshanjingdian',
		name: '潮汕景点评论',
		component: discusschaoshanjingdian
	}
	,{
		path: '/discussjiudiankefang',
		name: '酒店客房评论',
		component: discussjiudiankefang
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
