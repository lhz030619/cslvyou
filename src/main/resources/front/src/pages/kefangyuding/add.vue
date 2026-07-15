






























<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="预定编号" prop="yudingbianhao">
				<el-input v-model="ruleForm.yudingbianhao" placeholder="预定编号" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="酒店名称" prop="jiudianmingcheng">
				<el-input v-model="ruleForm.jiudianmingcheng" 
					placeholder="酒店名称" clearable :readonly="ro.jiudianmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="客房类型" prop="kefangleixing">
				<el-input v-model="ruleForm.kefangleixing" 
					placeholder="客房类型" clearable :readonly="ro.kefangleixing"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="客房价格" prop="kefangjiage">
				<el-input-number v-model="ruleForm.kefangjiage" placeholder="客房价格" :disabled="ro.kefangjiage"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="天数" prop="tianshu">
				<el-input v-model="tianshu" placeholder="天数" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="总金额" prop="zongjine">
				<el-input v-model="zongjine" placeholder="总金额" disabled></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="客房图片" v-if="type!='cross' || (type=='cross' && !ro.kefangtupian)" prop="kefangtupian">
				<file-upload
					tip="点击上传客房图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.kefangtupian"
					:fileUrls="ruleForm.kefangtupian?ruleForm.kefangtupian:''"
					@change="kefangtupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="客房图片" prop="kefangtupian">
				<img v-if="ruleForm.kefangtupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.kefangtupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.kefangtupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="用户账号" prop="yonghuzhanghao">
				<el-input v-model="ruleForm.yonghuzhanghao" 
					placeholder="用户账号" clearable :readonly="ro.yonghuzhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="用户姓名" prop="yonghuxingming">
				<el-input v-model="ruleForm.yonghuxingming" 
					placeholder="用户姓名" clearable :readonly="ro.yonghuxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="联系方式" prop="lianxifangshi">
				<el-input v-model="ruleForm.lianxifangshi" 
					placeholder="联系方式" clearable :readonly="ro.lianxifangshi"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="商家账号" prop="shangjiazhanghao">
				<el-input v-model="ruleForm.shangjiazhanghao" 
					placeholder="商家账号" clearable :readonly="ro.shangjiazhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="商家名称" prop="shangjiamingcheng">
				<el-input v-model="ruleForm.shangjiamingcheng" 
					placeholder="商家名称" clearable :readonly="ro.shangjiamingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="开始时间" prop="startdate">
				<el-date-picker
					:disabled="ro.startdate"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.startdate" 
					type="date"
					:picker-options="startdatePickerOptions"
					placeholder="开始时间">
				</el-date-picker> 
			</el-form-item>
			<el-form-item class="add-item" label="结束时间" prop="enddate">
				<el-date-picker
					:disabled="ro.enddate"
					format="yyyy 年 MM 月 dd 日"
					value-format="yyyy-MM-dd"
					v-model="ruleForm.enddate" 
					type="date"
					:picker-options="enddatePickerOptions"
					placeholder="结束时间">
				</el-date-picker> 
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit(null)">
					<span class="icon iconfont icon-xiugai17"></span>
					<span class="text">提交信息</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu8"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					yudingbianhao : false,
					jiudianmingcheng : false,
					kefangleixing : false,
					kefangjiage : false,
					tianshu : false,
					zongjine : false,
					kefangtupian : false,
					yonghuzhanghao : false,
					yonghuxingming : false,
					lianxifangshi : false,
					shangjiazhanghao : false,
					shangjiamingcheng : false,
					startdate : false,
					enddate : false,
					ispay : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					yudingbianhao: this.getUUID(),
					jiudianmingcheng: '',
					kefangleixing: '',
					kefangjiage: '',
					tianshu: '',
					zongjine: '',
					kefangtupian: '',
					yonghuzhanghao: '',
					yonghuxingming: '',
					lianxifangshi: '',
					shangjiazhanghao: '',
					shangjiamingcheng: '',
					startdate: '',
					enddate: '',
				},

				// 只能选择今天和之后日期
				startdatePickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now() - 8.64e7;
					}
				},
				// 只能选择今天之后日期
				enddatePickerOptions: {
					disabledDate(time) {
						return time.getTime() < Date.now();
					}
				},
				rules: {
					yudingbianhao: [
					],
					jiudianmingcheng: [
						{ required: true, message: '酒店名称不能为空', trigger: 'blur' },
					],
					kefangleixing: [
						{ required: true, message: '客房类型不能为空', trigger: 'blur' },
					],
					kefangjiage: [
						{ required: true, message: '客房价格不能为空', trigger: 'blur' },
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					tianshu: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					zongjine: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					kefangtupian: [
					],
					yonghuzhanghao: [
					],
					yonghuxingming: [
					],
					lianxifangshi: [
					],
					shangjiazhanghao: [
					],
					shangjiamingcheng: [
					],
					startdate: [
					],
					enddate: [
					],
					ispay: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},
			tianshu : {
				get: function () {
					let d = this.ruleForm
					let a = 'd1.startdate-d1.enddate'
					let n = a.split('-')
					let day = this.getDay(d[n[0].split('d1.')[1]], d[n[1].split('d1.')[1]])
					this.ruleForm.tianshu = day?day:0
					return day?day:0
				}
				
			},
			zongjine : {
				get: function () {
					let c = this.ruleForm
					let a = c.tianshu*c.kefangjiage
					this.ruleForm.zongjine = a?Number(Number(a).toFixed(2)):0
					return a?Number(Number(a).toFixed(2)):0
				}
				
			},



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
		},
		methods: {
			// 获取日期间隔 单位天
			getDay(first, last) {
				let date1 = new Date(first)
				let date2 = new Date(last)
				let a = date1.getTime();
				let b = date2.getTime();
				var count = 0;
				for (var i = a; i < b; i += 24 * 3600 * 1000) {
					count++;
				}
				return count;
			},
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='yudingbianhao'){
							this.ruleForm.yudingbianhao = obj[o];
							this.ro.yudingbianhao = true;
							continue;
						}
						if(o=='jiudianmingcheng'){
							this.ruleForm.jiudianmingcheng = obj[o];
							this.ro.jiudianmingcheng = true;
							continue;
						}
						if(o=='kefangleixing'){
							this.ruleForm.kefangleixing = obj[o];
							this.ro.kefangleixing = true;
							continue;
						}
						if(o=='kefangjiage'){
							this.ruleForm.kefangjiage = obj[o];
							this.ro.kefangjiage = true;
							continue;
						}
						if(o=='tianshu'){
							this.ruleForm.tianshu = obj[o];
							this.ro.tianshu = true;
							continue;
						}
						if(o=='zongjine'){
							this.ruleForm.zongjine = obj[o];
							this.ro.zongjine = true;
							continue;
						}
						if(o=='kefangtupian'){
							this.ruleForm.kefangtupian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.kefangtupian = true;
							continue;
						}
						if(o=='yonghuzhanghao'){
							this.ruleForm.yonghuzhanghao = obj[o];
							this.ro.yonghuzhanghao = true;
							continue;
						}
						if(o=='yonghuxingming'){
							this.ruleForm.yonghuxingming = obj[o];
							this.ro.yonghuxingming = true;
							continue;
						}
						if(o=='lianxifangshi'){
							this.ruleForm.lianxifangshi = obj[o];
							this.ro.lianxifangshi = true;
							continue;
						}
						if(o=='shangjiazhanghao'){
							this.ruleForm.shangjiazhanghao = obj[o];
							this.ro.shangjiazhanghao = true;
							continue;
						}
						if(o=='shangjiamingcheng'){
							this.ruleForm.shangjiamingcheng = obj[o];
							this.ro.shangjiamingcheng = true;
							continue;
						}
						if(o=='startdate'){
							this.ruleForm.startdate = obj[o];
							this.ro.startdate = true;
							continue;
						}
						if(o=='enddate'){
							this.ruleForm.enddate = obj[o];
							this.ro.enddate = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if((json.yonghuzhanghao!=''&&json.yonghuzhanghao) || json.yonghuzhanghao==0){
							this.ruleForm.yonghuzhanghao = json.yonghuzhanghao;
							this.ro.yonghuzhanghao = true;
						}
						if((json.yonghuxingming!=''&&json.yonghuxingming) || json.yonghuxingming==0){
							this.ruleForm.yonghuxingming = json.yonghuxingming;
							this.ro.yonghuxingming = true;
						}
						if((json.lianxifangshi!=''&&json.lianxifangshi) || json.lianxifangshi==0){
							this.ruleForm.lianxifangshi = json.lianxifangshi;
							this.ro.lianxifangshi = true;
						}
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit(null)
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			async info() {
				await this.$http.get(`kefangyuding/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			areTimeRangesOverlapping(start1, end1, start2, end2) {
				// 将字符串时间转换为 Date 对象
				const date1Start = new Date(start1);
				const date1End = new Date(end1);
				const date2Start = new Date(start2);
				const date2End = new Date(end2);
				// 检查是否有重叠
				// 情况1: 时间段1在时间段2之后开始且在时间段2结束之前结束
				// 情况2: 时间段2在时间段1之后开始且在时间段1结束之前结束
				return (date1Start <= date2End && date1End >= date2Start) ||
						(date2Start <= date1End && date2End >= date1Start);
			},
			// 提交
			async onSubmit(subMitType=null) {
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.ruleForm.tianshu==0){
							this.$message.error('天数不能为空')
							return false
						}
						if(this.ruleForm.zongjine==0){
							this.$message.error('总金额不能为空')
							return false
						}
						if(this.ruleForm.yudingbianhao){
							this.ruleForm.yudingbianhao = String(this.ruleForm.yudingbianhao)
						}
						if(!this.ruleForm.id) {
							delete this.ruleForm.userid
						}
						let type = true
						let time = ''
						await this.$http.get('kefangyuding/list', {
							params: {
								jiudianmingcheng: this.ruleForm.jiudianmingcheng,
							}
						}).then(rs=>{
							if(rs.data.data.list.length) {
								for(let x in rs.data.data.list) {
									if(this.areTimeRangesOverlapping(this.ruleForm.startdate,this.ruleForm.enddate,rs.data.data.list[x].startdate,rs.data.data.list[x].enddate)) {
										time = `${rs.data.data.list[x].startdate}-${rs.data.data.list[x].enddate}`
										type = false
									}
								}
							}
						})
						if(!type) {
							this.$message.error(`${time}时间内被预约`)
							return false
						}
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`kefangyuding/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										if(this.isBackAuth('kefangyuding','支付')&&this.type=='cross'){
											this.$confirm('是否跳转支付？') .then(_ => {
												let jumpParams = {
													id: res.data.data,
													centerType: 1
												}
												this.$router.push({path: '/index/kefangyudingDetail', query: jumpParams});
											}).catch(_ => {
												this.$router.go(-1);
											});
										}else {
											this.$router.go(-1);
										}
										
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			kefangtupianUploadChange(fileUrls) {
				this.ruleForm.kefangtupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 10% 40px;
		margin: 10px auto;
		background: none;
		width: 100%;
		position: relative;
		.add-update-form {
			border: 0px solid #eee;
			border-radius: 10px;
			padding: 40px 20% 20px 10%;
			background: none;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 0;
				margin: 0 0 24px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					white-space: nowrap;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
				}
				.el-input {
					width: 100%;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #000;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #000;
					border-radius: 0px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 100%;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #000;
					border-radius: 0px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 100%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #000;
					border-radius: 0px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px 0 30px;
					box-shadow: none;
					outline: none;
					color: #999;
					background: #eee;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px solid #eee;
					cursor: pointer;
					border-radius: 0px;
					color: #999;
					width: 80px;
					font-size: 26px;
					line-height: 80px;
					text-align: center;
					height: 80px;
				}
				/deep/ .el-upload__tip {
					color: #666;
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #000;
					border-radius: 0px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #999;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.editor /deep/.ql-toolbar {
					border: 1px solid #eee;
					background: none;
					border-width: 1px 1px 0;
				}
				.editor /deep/.ql-container {
					border: 1px solid #eee;
					background: none;
					min-height: 180px;
				}
				.editor /deep/.ql-container .ql-blank::before {
					color: #999;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #000;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #666;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #ddd;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 1px solid #000;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 15px;
					margin: 0 20px 0 0;
					outline: none;
					background: #000;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
						font-size: 16px;
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #000;
					}
					.text {
						color: #000;
					}
				}
				.closeBtn {
					border: 1px solid #000;
					cursor: pointer;
					border-radius: 20px;
					padding: 0 15px;
					margin: 0 20px 0 0;
					outline: none;
					background: #000;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: #fff;
						font-size: 18px;
					}
					.text {
						color: #fff;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
					}
					.text {
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
