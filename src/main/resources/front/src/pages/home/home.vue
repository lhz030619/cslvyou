<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">公告栏</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list31 index-pv1">
				<div class="list31-div">
					<div v-if="newsList.length>0" class="list-body-left" @click="toDetail('newsDetail', newsList[0])">
						<div class="img">
							<img :src="baseUrl + (newsList[0].picture?newsList[0].picture.split(',')[0]:'')">
						</div>
						<div class="infoBox">
							<div class="time-item">
								<div class="day">
									{{newsList[0].addtime.split(' ')[0].split('-')[2]}}
								</div>
								<div class="month">
									{{newsList[0].addtime.split(' ')[0].split('-')[0]}}
									-
									{{newsList[0].addtime.split(' ')[0].split('-')[1]}}
								</div>
							</div>
							<div class="name">{{newsList[0].title}}</div>
							<div class="desc">{{newsList[0].introduction}}</div>
						</div>
					</div>
					<div class="list-body-center">
						<div v-if="newsList.length>1" class="list-item1" @click="toDetail('newsDetail', newsList[1])">
							<div class="time-item">
								<div class="day">
									{{newsList[1].addtime.split(' ')[0].split('-')[2]}}
								</div>
								<div class="month">
									{{newsList[1].addtime.split(' ')[0].split('-')[0]}}
									-
									{{newsList[1].addtime.split(' ')[0].split('-')[1]}}
								</div>
							</div>
							<div class="name">{{newsList[1].title}}</div>
							<div class="desc">{{newsList[1].introduction}}</div>
						</div>
						<div v-if="newsList.length>2" class="list-item2" @click="toDetail('newsDetail', newsList[2])">
							<div class="time-item">
								<div class="day">
									{{newsList[2].addtime.split(' ')[0].split('-')[2]}}
								</div>
								<div class="month">
									{{newsList[2].addtime.split(' ')[0].split('-')[0]}}
									-
									{{newsList[2].addtime.split(' ')[0].split('-')[1]}}
								</div>
							</div>
							<div class="name">{{newsList[2].title}}</div>
							<div class="desc">{{newsList[2].introduction}}</div>
						</div>
					</div>
					<div class="list-body-right">
						<div class="list-item" v-for="(item,index) in newsList" :key="index" v-if="index>2&&index<(Number(4) + 3)" @click="toDetail('newsDetail', item)">
							<div class="time-item">
								<div class="day">
									{{item.addtime.split(' ')[0].split('-')[2]}}
								</div>
								<div class="month">
									{{item.addtime.split(' ')[0].split('-')[0]}}
									-
									{{item.addtime.split(' ')[0].split('-')[1]}}
								</div>
							</div>
							<div class="name">{{item.title}}</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendchaoshanmeishi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">潮汕美食推荐</span>
				<span class="recommend_subhead">{{'chaoshanmeishi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式六 -->
			<div class="list list6 index-pv1">
				<div class="list-body-left">
					<div v-if="chaoshanmeishiRecommend.length>0" @click="toDetail('chaoshanmeishiDetail', chaoshanmeishiRecommend[0])" class="list-item1 animation-box">
						<img v-if="preHttp(chaoshanmeishiRecommend[0].tupian)" :src="chaoshanmeishiRecommend[0].tupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (chaoshanmeishiRecommend[0].tupian?chaoshanmeishiRecommend[0].tupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanmeishiRecommend[0].meishimingcheng}}</div>
							<div class="name">{{chaoshanmeishiRecommend[0].meishifenlei}}</div>
							<div class="name">价格:{{chaoshanmeishiRecommend[0].jiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanmeishiRecommend[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanmeishiRecommend[0].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanmeishiRecommend[0].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanmeishiRecommend[0].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="chaoshanmeishiRecommend.length>1" @click="toDetail('chaoshanmeishiDetail', chaoshanmeishiRecommend[1])" class="list-item2 animation-box">
						<img v-if="preHttp(chaoshanmeishiRecommend[1].tupian)" :src="chaoshanmeishiRecommend[1].tupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (chaoshanmeishiRecommend[1].tupian?chaoshanmeishiRecommend[1].tupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanmeishiRecommend[1].meishimingcheng}}</div>
							<div class="name">{{chaoshanmeishiRecommend[1].meishifenlei}}</div>
							<div class="name">价格:{{chaoshanmeishiRecommend[1].jiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanmeishiRecommend[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanmeishiRecommend[1].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanmeishiRecommend[1].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanmeishiRecommend[1].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div v-if="chaoshanmeishiRecommend.length>2" class="list-item3 animation-box" @click="toDetail('chaoshanmeishiDetail', chaoshanmeishiRecommend[2])">
					<img v-if="preHttp(chaoshanmeishiRecommend[2].tupian)" :src="chaoshanmeishiRecommend[2].tupian.split(',')[0]" alt="" />
					<img v-else :src="baseUrl + (chaoshanmeishiRecommend[2].tupian?chaoshanmeishiRecommend[2].tupian.split(',')[0]:'')" alt="" />
					<div class="infoBox">
						<div class="name">{{chaoshanmeishiRecommend[2].meishimingcheng}}</div>
						<div class="name">{{chaoshanmeishiRecommend[2].meishifenlei}}</div>
						<div class="name">价格:{{chaoshanmeishiRecommend[2].jiage}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{chaoshanmeishiRecommend[2].addtime.split(' ')[0]}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{chaoshanmeishiRecommend[2].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{chaoshanmeishiRecommend[2].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan2"></span>
							<span class="label">点击量：</span>
							<span class="text">{{chaoshanmeishiRecommend[2].clicknum}}</span>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="chaoshanmeishiRecommend.length>3" @click="toDetail('chaoshanmeishiDetail', chaoshanmeishiRecommend[3])" class="list-item1 animation-box">
						<img v-if="preHttp(chaoshanmeishiRecommend[3].tupian)" :src="chaoshanmeishiRecommend[3].tupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (chaoshanmeishiRecommend[3].tupian?chaoshanmeishiRecommend[3].tupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanmeishiRecommend[3].meishimingcheng}}</div>
							<div class="name">{{chaoshanmeishiRecommend[3].meishifenlei}}</div>
							<div class="name">价格:{{chaoshanmeishiRecommend[3].jiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanmeishiRecommend[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanmeishiRecommend[3].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanmeishiRecommend[3].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanmeishiRecommend[3].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="chaoshanmeishiRecommend.length>4" @click="toDetail('chaoshanmeishiDetail', chaoshanmeishiRecommend[4])" class="list-item2 animation-box">
						<img v-if="preHttp(chaoshanmeishiRecommend[4].tupian)" :src="chaoshanmeishiRecommend[4].tupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (chaoshanmeishiRecommend[4].tupian?chaoshanmeishiRecommend[4].tupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanmeishiRecommend[4].meishimingcheng}}</div>
							<div class="name">{{chaoshanmeishiRecommend[4].meishifenlei}}</div>
							<div class="name">价格:{{chaoshanmeishiRecommend[4].jiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanmeishiRecommend[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanmeishiRecommend[4].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanmeishiRecommend[4].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanmeishiRecommend[4].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('chaoshanmeishi')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendchaoshanjingdian" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">潮汕景点推荐</span>
				<span class="recommend_subhead">{{'chaoshanjingdian'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式六 -->
			<div class="list list6 index-pv1">
				<div class="list-body-left">
					<div v-if="chaoshanjingdianRecommend.length>0" @click="toDetail('chaoshanjingdianDetail', chaoshanjingdianRecommend[0])" class="list-item1 animation-box">
						<img v-if="preHttp(chaoshanjingdianRecommend[0].jingdiantupian)" :src="chaoshanjingdianRecommend[0].jingdiantupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (chaoshanjingdianRecommend[0].jingdiantupian?chaoshanjingdianRecommend[0].jingdiantupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanjingdianRecommend[0].jingdianmingcheng}}</div>
							<div class="name">{{chaoshanjingdianRecommend[0].jingdianleixing}}</div>
							<div class="name">门票价格:{{chaoshanjingdianRecommend[0].menpiaojiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanjingdianRecommend[0].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{chaoshanjingdianRecommend[0].shangjiazhanghao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanjingdianRecommend[0].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanjingdianRecommend[0].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanjingdianRecommend[0].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="chaoshanjingdianRecommend.length>1" @click="toDetail('chaoshanjingdianDetail', chaoshanjingdianRecommend[1])" class="list-item2 animation-box">
						<img v-if="preHttp(chaoshanjingdianRecommend[1].jingdiantupian)" :src="chaoshanjingdianRecommend[1].jingdiantupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (chaoshanjingdianRecommend[1].jingdiantupian?chaoshanjingdianRecommend[1].jingdiantupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanjingdianRecommend[1].jingdianmingcheng}}</div>
							<div class="name">{{chaoshanjingdianRecommend[1].jingdianleixing}}</div>
							<div class="name">门票价格:{{chaoshanjingdianRecommend[1].menpiaojiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanjingdianRecommend[1].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{chaoshanjingdianRecommend[1].shangjiazhanghao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanjingdianRecommend[1].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanjingdianRecommend[1].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanjingdianRecommend[1].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
				<div v-if="chaoshanjingdianRecommend.length>2" class="list-item3 animation-box" @click="toDetail('chaoshanjingdianDetail', chaoshanjingdianRecommend[2])">
					<img v-if="preHttp(chaoshanjingdianRecommend[2].jingdiantupian)" :src="chaoshanjingdianRecommend[2].jingdiantupian.split(',')[0]" alt="" />
					<img v-else :src="baseUrl + (chaoshanjingdianRecommend[2].jingdiantupian?chaoshanjingdianRecommend[2].jingdiantupian.split(',')[0]:'')" alt="" />
					<div class="infoBox">
						<div class="name">{{chaoshanjingdianRecommend[2].jingdianmingcheng}}</div>
						<div class="name">{{chaoshanjingdianRecommend[2].jingdianleixing}}</div>
						<div class="name">门票价格:{{chaoshanjingdianRecommend[2].menpiaojiage}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{chaoshanjingdianRecommend[2].addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{chaoshanjingdianRecommend[2].shangjiazhanghao}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{chaoshanjingdianRecommend[2].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{chaoshanjingdianRecommend[2].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan2"></span>
							<span class="label">点击量：</span>
							<span class="text">{{chaoshanjingdianRecommend[2].clicknum}}</span>
						</div>
					</div>
				</div>
				<div class="list-body-right">
					<div v-if="chaoshanjingdianRecommend.length>3" @click="toDetail('chaoshanjingdianDetail', chaoshanjingdianRecommend[3])" class="list-item1 animation-box">
						<img v-if="preHttp(chaoshanjingdianRecommend[3].jingdiantupian)" :src="chaoshanjingdianRecommend[3].jingdiantupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl +  (chaoshanjingdianRecommend[3].jingdiantupian?chaoshanjingdianRecommend[3].jingdiantupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanjingdianRecommend[3].jingdianmingcheng}}</div>
							<div class="name">{{chaoshanjingdianRecommend[3].jingdianleixing}}</div>
							<div class="name">门票价格:{{chaoshanjingdianRecommend[3].menpiaojiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanjingdianRecommend[3].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{chaoshanjingdianRecommend[3].shangjiazhanghao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanjingdianRecommend[3].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanjingdianRecommend[3].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanjingdianRecommend[3].clicknum}}</span>
							</div>
						</div>
					</div>
					<div v-if="chaoshanjingdianRecommend.length>4" @click="toDetail('chaoshanjingdianDetail', chaoshanjingdianRecommend[4])" class="list-item2 animation-box">
						<img v-if="preHttp(chaoshanjingdianRecommend[4].jingdiantupian)" :src="chaoshanjingdianRecommend[4].jingdiantupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (chaoshanjingdianRecommend[4].jingdiantupian?chaoshanjingdianRecommend[4].jingdiantupian.split(',')[0]:'')" alt="" />
						<div class="infoBox">
							<div class="name">{{chaoshanjingdianRecommend[4].jingdianmingcheng}}</div>
							<div class="name">{{chaoshanjingdianRecommend[4].jingdianleixing}}</div>
							<div class="name">门票价格:{{chaoshanjingdianRecommend[4].menpiaojiage}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{chaoshanjingdianRecommend[4].addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{chaoshanjingdianRecommend[4].shangjiazhanghao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{chaoshanjingdianRecommend[4].thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{chaoshanjingdianRecommend[4].storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{chaoshanjingdianRecommend[4].clicknum}}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('chaoshanjingdian')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				chaoshanmeishiRecommend: [],
				chaoshanjingdianRecommend: [],





			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendchaoshanmeishi',css:'animate__'},
					{id:'animate_recommendchaoshanjingdian',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 8,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "chaoshanmeishi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "chaoshanmeishi/autoSort2";
				}
				data = {
					page: 1,
					limit: 5,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.chaoshanmeishiRecommend = res.data.data.list;
					}
				});
				autoSortUrl = "chaoshanjingdian/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "chaoshanjingdian/autoSort2";
				}
				data = {
					page: 1,
					limit: 5,
					onshelves: 1,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.chaoshanjingdianRecommend = res.data.data.list;
					}
				});
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0;
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.news {
			padding: 0px 10% 40px;
			margin: 0 auto;
			background: #F6F6F6;
			width: 100%;
			position: relative;
			order: 12;
			.news_title_box {
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				.news_title {
					padding: 0 0 16px;
					color: #000;
					background: url(http://codegen.caihongy.cn/20251205/71e1fc1f994a476bac2b5c5561524981.png) no-repeat bottom center;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: center;
				}
				.news_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: 100%;
					font-size: 16px;
					line-height: 2;
					text-align: centere;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list31 {
				margin: 40px auto 0;
				width: 100%;
				transition: all ease 1s;
				.list31-div {
					display: inline-block;
					width: 100%;
					.list-body-left {
						margin: 0 0.6% 0 0;
						display: inline-block;
						width: 30%;
						float: left;
						transition: all ease .3s;
						.img {
							overflow: hidden;
							width: 100%;
							img {
								object-fit: cover;
								width: 100%;
								transition: all ease .3s;
								height: 280px;
							}
						}
						.infoBox {
							padding: 0 30px;
							background: #f7f7f7;
							width: 100%;
							box-sizing: border-box;
							height: 270px;
							.time-item {
								border: 1px solid #dbdbdb;
								padding: 22px 0 16px;
								color: #999;
								background: url(http://codegen.caihongy.cn/20250613/bde6cdff10c94172bfe2c4e01f481195.png) right 54px no-repeat;
								font-weight: bold;
								font-size: 48px;
								border-width: 0 0 1px;
								line-height: 50px;
								transition: all ease .3s;
								.day {
									font-size: inherit;
								}
								.month {
									font-weight: initial;
									display: block;
									font-size: 16px;
									line-height: 20px;
								}
							}
							.name {
								margin: 30px 0 0;
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-size: 16px;
								line-height: 36px;
								text-overflow: ellipsis;
							}
							.desc {
								margin: 14px 0 0;
								overflow: hidden;
								color: #666;
								display: -webkit-box;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
						}
					}
					.list-body.left:hover {
						cursor: pointer;
						box-shadow: 0 0 10px 0 rgba(0, 0, 0, .3);
						.img {
							img {
								transform: scale(1.1);
							}
						}
						.infoBox {
							.time-item {
								color: #222;
							}
						}
					}
					.list-body-center {
						margin: 0 0.6% 0 0;
						width: 30%;
						float: left;
						.list-item1 {
							padding: 0 30px;
							margin: 0 0 10px;
							background: #f4f4f4;
							width: 100%;
							box-sizing: border-box;
							transition: all ease .3s;
							height: 270px;
							.time-item {
								border: 1px solid #dbdbdb;
								padding: 22px 0 16px;
								color: #999;
								background: url(http://codegen.caihongy.cn/20250613/bde6cdff10c94172bfe2c4e01f481195.png) right 54px no-repeat;
								font-weight: bold;
								font-size: 48px;
								border-width: 0 0 1px;
								line-height: 50px;
								transition: all ease .3s;
								.day {
									font-size: inherit;
								}
								.month {
									font-weight: initial;
									display: block;
									font-size: 16px;
									line-height: 20px;
								}
							}
							.name {
								margin: 30px 0 0;
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-size: 16px;
								line-height: 36px;
								text-overflow: ellipsis;
							}
							.desc {
								margin: 14px 0 0;
								overflow: hidden;
								color: #666;
								display: -webkit-box;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
						}
						.list-item1:hover {
							cursor: pointer;
							box-shadow: 0 0 10px 0 rgba(0, 0, 0, .3);
							.time-item {
								color: #222;
							}
						}
						.list-item2 {
							padding: 0 30px;
							margin: 0 0 10px;
							background: #f4f4f4;
							width: 100%;
							box-sizing: border-box;
							transition: all ease .3s;
							height: 270px;
							.time-item {
								border: 1px solid #dbdbdb;
								padding: 22px 0 16px;
								color: #999;
								background: url(http://codegen.caihongy.cn/20250613/bde6cdff10c94172bfe2c4e01f481195.png) right 54px no-repeat;
								font-weight: bold;
								font-size: 48px;
								border-width: 0 0 1px;
								line-height: 50px;
								transition: all ease .3s;
								.day {
									font-size: inherit;
								}
								.month {
									font-weight: initial;
									display: block;
									font-size: 16px;
									line-height: 20px;
								}
							}
							.name {
								margin: 30px 0 0;
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-size: 16px;
								line-height: 36px;
								text-overflow: ellipsis;
							}
							.desc {
								margin: 14px 0 0;
								overflow: hidden;
								color: #666;
								display: -webkit-box;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
						}
						.list-item2:hover {
							cursor: pointer;
							box-shadow: 0 0 10px 0 rgba(0, 0, 0, .3);
							.time-item {
								color: #222;
							}
						}
					}
					.list-body-right {
						width: 38.75%;
						float: left;
						.list-item {
							padding: 30px;
							margin: 0 0 10px;
							background: #f4f4f4 url(http://codegen.caihongy.cn/20250613/bde6cdff10c94172bfe2c4e01f481195.png) 95% 60px no-repeat;
							width: 100%;
							box-sizing: border-box;
							transition: all ease .3s;
							height: 130px;
							.time-item {
								margin: 0 30px 0 0;
								color: #999;
								font-weight: bold;
								font-size: 48px;
								line-height: 50px;
								float: left;
								transition: all ease .3s;
								.day {
									font-size: inherit;
								}
								.month {
									font-weight: initial;
									display: block;
									font-size: 16px;
									line-height: 20px;
								}
							}
							.name {
								margin: 30px 0 0;
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								display: -webkit-box;
								font-size: 16px;
								line-height: 36px;
								text-overflow: ellipsis;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 2;
							}
						}
						.list-item:hover {
							cursor: pointer;
							box-shadow: 0 0 10px 0 rgba(0, 0, 0, .3);
							.time-item {
								color: #222;
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				margin: 30px auto 0;
				display: none;
				line-height: 40px;
				right: 7%;
				border-radius: 0px;
				top: 10px;
				background: #6aac5a;
				width: 120px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: none;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
		.recommend {
			padding: 0 10% 60px;
			margin: 0 auto 0;
			background: none;
			width: 100%;
			position: relative;
			order: 1;
			.recommend_title_box {
				margin: 20px auto;
				background: none;
				display: flex;
				width: 100%;
				justify-content: center;
				flex-wrap: wrap;
				.recommend_title {
					padding: 0 0 16px;
					color: #000;
					background: url(http://codegen.caihongy.cn/20251205/71e1fc1f994a476bac2b5c5561524981.png) no-repeat bottom center;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: center;
				}
				.recommend_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: block;
					width: auto;
					font-size: 18px;
					line-height: 30px;
					text-align: left;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list6 {
				padding: 10px 0;
				color: #fff;
				background: none;
				display: flex;
				width: 100%;
				font-size: 14px;
				height: auto;
				.list-body-left {
					margin: 0 10px 0 0;
					width: calc(33% - 10px);
					height: 275px;
					.list-item1 {
						cursor: pointer;
						margin: 0 0 20px;
						width: 100%;
						position: relative;
						height: 275px;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 100%;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						margin: 20px 0 0;
						width: 100%;
						position: relative;
						height: 275px;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 100%;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
				.list-item3 {
					cursor: pointer;
					margin: 0 10px;
					width: calc(34% - 20px);
					position: relative;
					height: 570px;
					img {
						object-fit: cover;
						width: 100%;
						float: left;
						height: 100%;
					}
					.infoBox {
						padding: 10px 0;
						align-content: center;
						left: 0;
						bottom: 0;
						background: rgba(0,0,0,.3);
						display: flex;
						width: 100%;
						align-items: center;
						position: absolute;
						flex-wrap: wrap;
						.name {
							padding: 0 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							width: 100%;
							font-size: 15px;
							line-height: 26px;
							text-overflow: ellipsis;
						}
						.price {
							padding: 0 10px;
							color: #f00;
							width: 100%;
							font-size: 16px;
							line-height: 1.5;
						}
						.time_item {
							padding: 0 10px;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.publisher_item {
							padding: 0 10px;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.like_item {
							padding: 0 10px;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.collect_item {
							padding: 0 10px;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
						.view_item {
							padding: 0 10px;
							.icon {
								margin: 0 2px 0 0;
								line-height: 1.5;
							}
							.label {
								line-height: 1.5;
							}
							.text {
								line-height: 1.5;
							}
						}
					}
				}
				.list-body-right {
					margin: 0 0 0 10px;
					width: calc(33% - 10px);
					height: 275px;
					.list-item1 {
						cursor: pointer;
						margin: 0 0 20px;
						width: 100%;
						position: relative;
						height: 275px;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 100%;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
					.list-item2 {
						cursor: pointer;
						margin: 20px 0 0;
						width: 100%;
						position: relative;
						height: 275px;
						img {
							object-fit: cover;
							width: 100%;
							float: left;
							height: 100%;
						}
						.infoBox {
							padding: 10px 0;
							align-content: center;
							left: 0;
							bottom: 0;
							background: rgba(0,0,0,.3);
							display: flex;
							width: 100%;
							align-items: center;
							position: absolute;
							flex-wrap: wrap;
							.name {
								padding: 0 10px;
								overflow: hidden;
								color: #fff;
								white-space: nowrap;
								width: 100%;
								font-size: 15px;
								line-height: 26px;
								text-overflow: ellipsis;
							}
							.price {
								padding: 0 10px;
								color: #f00;
								width: 100%;
								font-size: 16px;
								line-height: 1.5;
							}
							.time_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.publisher_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.like_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.collect_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
							.view_item {
								padding: 0 10px;
								.icon {
									margin: 0 2px 0 0;
									line-height: 1.5;
								}
								.label {
									line-height: 1.5;
								}
								.text {
									line-height: 1.5;
								}
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 0px;
				margin: 0px auto 0;
				top: 0;
				background: #6aac5a;
				display: none;
				width: 120px;
				line-height: 40px;
				justify-content: center;
				position: absolute;
				right: 7%;
				.text {
					margin: 0 5px 0 0;
					color: #fff;
					font-size: 16px;
					order: 2;
				}
				.icon {
					margin: 0 10px 0 0;
					color: #fff;
					display: none;
					width: auto;
					font-size: 18px;
					height: 7px;
				}
			}
		}
	}
</style>
