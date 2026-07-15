import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import shangjiaList from '../pages/shangjia/list'
import shangjiaDetail from '../pages/shangjia/detail'
import shangjiaAdd from '../pages/shangjia/add'
import meishifenleiList from '../pages/meishifenlei/list'
import meishifenleiDetail from '../pages/meishifenlei/detail'
import meishifenleiAdd from '../pages/meishifenlei/add'
import chaoshanmeishiList from '../pages/chaoshanmeishi/list'
import chaoshanmeishiDetail from '../pages/chaoshanmeishi/detail'
import chaoshanmeishiAdd from '../pages/chaoshanmeishi/add'
import jingdianleixingList from '../pages/jingdianleixing/list'
import jingdianleixingDetail from '../pages/jingdianleixing/detail'
import jingdianleixingAdd from '../pages/jingdianleixing/add'
import chaoshanjingdianList from '../pages/chaoshanjingdian/list'
import chaoshanjingdianDetail from '../pages/chaoshanjingdian/detail'
import chaoshanjingdianAdd from '../pages/chaoshanjingdian/add'
import menpiaogoumaiList from '../pages/menpiaogoumai/list'
import menpiaogoumaiDetail from '../pages/menpiaogoumai/detail'
import menpiaogoumaiAdd from '../pages/menpiaogoumai/add'
import kefangleixingList from '../pages/kefangleixing/list'
import kefangleixingDetail from '../pages/kefangleixing/detail'
import kefangleixingAdd from '../pages/kefangleixing/add'
import jiudiankefangList from '../pages/jiudiankefang/list'
import jiudiankefangDetail from '../pages/jiudiankefang/detail'
import jiudiankefangAdd from '../pages/jiudiankefang/add'
import kefangyudingList from '../pages/kefangyuding/list'
import kefangyudingDetail from '../pages/kefangyuding/detail'
import kefangyudingAdd from '../pages/kefangyuding/add'
import ruzhudengjiList from '../pages/ruzhudengji/list'
import ruzhudengjiDetail from '../pages/ruzhudengji/detail'
import ruzhudengjiAdd from '../pages/ruzhudengji/add'
import xingchengguihuaList from '../pages/xingchengguihua/list'
import xingchengguihuaDetail from '../pages/xingchengguihua/detail'
import xingchengguihuaAdd from '../pages/xingchengguihua/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import smsregistercodeList from '../pages/smsregistercode/list'
import smsregistercodeDetail from '../pages/smsregistercode/detail'
import smsregistercodeAdd from '../pages/smsregistercode/add'
import discusschaoshanmeishiList from '../pages/discusschaoshanmeishi/list'
import discusschaoshanmeishiDetail from '../pages/discusschaoshanmeishi/detail'
import discusschaoshanmeishiAdd from '../pages/discusschaoshanmeishi/add'
import discusschaoshanjingdianList from '../pages/discusschaoshanjingdian/list'
import discusschaoshanjingdianDetail from '../pages/discusschaoshanjingdian/detail'
import discusschaoshanjingdianAdd from '../pages/discusschaoshanjingdian/add'
import discussjiudiankefangList from '../pages/discussjiudiankefang/list'
import discussjiudiankefangDetail from '../pages/discussjiudiankefang/detail'
import discussjiudiankefangAdd from '../pages/discussjiudiankefang/add'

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
					path: 'storeup',
					component: Storeup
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
					path: 'shangjia',
					component: shangjiaList
				},
				{
					path: 'shangjiaDetail',
					component: shangjiaDetail
				},
				{
					path: 'shangjiaAdd',
					component: shangjiaAdd
				},
				{
					path: 'meishifenlei',
					component: meishifenleiList
				},
				{
					path: 'meishifenleiDetail',
					component: meishifenleiDetail
				},
				{
					path: 'meishifenleiAdd',
					component: meishifenleiAdd
				},
				{
					path: 'chaoshanmeishi',
					component: chaoshanmeishiList
				},
				{
					path: 'chaoshanmeishiDetail',
					component: chaoshanmeishiDetail
				},
				{
					path: 'chaoshanmeishiAdd',
					component: chaoshanmeishiAdd
				},
				{
					path: 'jingdianleixing',
					component: jingdianleixingList
				},
				{
					path: 'jingdianleixingDetail',
					component: jingdianleixingDetail
				},
				{
					path: 'jingdianleixingAdd',
					component: jingdianleixingAdd
				},
				{
					path: 'chaoshanjingdian',
					component: chaoshanjingdianList
				},
				{
					path: 'chaoshanjingdianDetail',
					component: chaoshanjingdianDetail
				},
				{
					path: 'chaoshanjingdianAdd',
					component: chaoshanjingdianAdd
				},
				{
					path: 'menpiaogoumai',
					component: menpiaogoumaiList
				},
				{
					path: 'menpiaogoumaiDetail',
					component: menpiaogoumaiDetail
				},
				{
					path: 'menpiaogoumaiAdd',
					component: menpiaogoumaiAdd
				},
				{
					path: 'kefangleixing',
					component: kefangleixingList
				},
				{
					path: 'kefangleixingDetail',
					component: kefangleixingDetail
				},
				{
					path: 'kefangleixingAdd',
					component: kefangleixingAdd
				},
				{
					path: 'jiudiankefang',
					component: jiudiankefangList
				},
				{
					path: 'jiudiankefangDetail',
					component: jiudiankefangDetail
				},
				{
					path: 'jiudiankefangAdd',
					component: jiudiankefangAdd
				},
				{
					path: 'kefangyuding',
					component: kefangyudingList
				},
				{
					path: 'kefangyudingDetail',
					component: kefangyudingDetail
				},
				{
					path: 'kefangyudingAdd',
					component: kefangyudingAdd
				},
				{
					path: 'ruzhudengji',
					component: ruzhudengjiList
				},
				{
					path: 'ruzhudengjiDetail',
					component: ruzhudengjiDetail
				},
				{
					path: 'ruzhudengjiAdd',
					component: ruzhudengjiAdd
				},
				{
					path: 'xingchengguihua',
					component: xingchengguihuaList
				},
				{
					path: 'xingchengguihuaDetail',
					component: xingchengguihuaDetail
				},
				{
					path: 'xingchengguihuaAdd',
					component: xingchengguihuaAdd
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
					path: 'smsregistercode',
					component: smsregistercodeList
				},
				{
					path: 'smsregistercodeDetail',
					component: smsregistercodeDetail
				},
				{
					path: 'smsregistercodeAdd',
					component: smsregistercodeAdd
				},
				{
					path: 'discusschaoshanmeishi',
					component: discusschaoshanmeishiList
				},
				{
					path: 'discusschaoshanmeishiDetail',
					component: discusschaoshanmeishiDetail
				},
				{
					path: 'discusschaoshanmeishiAdd',
					component: discusschaoshanmeishiAdd
				},
				{
					path: 'discusschaoshanjingdian',
					component: discusschaoshanjingdianList
				},
				{
					path: 'discusschaoshanjingdianDetail',
					component: discusschaoshanjingdianDetail
				},
				{
					path: 'discusschaoshanjingdianAdd',
					component: discusschaoshanjingdianAdd
				},
				{
					path: 'discussjiudiankefang',
					component: discussjiudiankefangList
				},
				{
					path: 'discussjiudiankefangDetail',
					component: discussjiudiankefangDetail
				},
				{
					path: 'discussjiudiankefangAdd',
					component: discussjiudiankefangAdd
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
