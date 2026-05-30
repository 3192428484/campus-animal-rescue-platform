<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="宠物昵称" prop="chongwunicheng" >
					<el-input v-model="ruleForm.chongwunicheng" placeholder="宠物昵称" clearable  :readonly="ro.chongwunicheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="宠物昵称" prop="chongwunicheng" >
					<el-input v-model="ruleForm.chongwunicheng" placeholder="宠物昵称" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="宠物分类" prop="chongwufenlei" >
					<el-select :disabled="ro.chongwufenlei" v-model="ruleForm.chongwufenlei" placeholder="请选择宠物分类" >
						<el-option
							v-for="(item,index) in chongwufenleiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="宠物分类" prop="chongwufenlei" >
					<el-input v-model="ruleForm.chongwufenlei"
						placeholder="宠物分类" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="身体状况" prop="shentizhuangkuang" >
					<el-select :disabled="ro.shentizhuangkuang" v-model="ruleForm.shentizhuangkuang" placeholder="请选择身体状况" >
						<el-option
							v-for="(item,index) in shentizhuangkuangOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="身体状况" prop="shentizhuangkuang" >
					<el-input v-model="ruleForm.shentizhuangkuang"
						placeholder="身体状况" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="宠物性别" prop="chongwuxingbie" >
					<el-select :disabled="ro.chongwuxingbie" v-model="ruleForm.chongwuxingbie" placeholder="请选择宠物性别" >
						<el-option
							v-for="(item,index) in chongwuxingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="宠物性别" prop="chongwuxingbie" >
					<el-input v-model="ruleForm.chongwuxingbie"
						placeholder="宠物性别" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="状态" prop="zhuangtai" >
					<el-select :disabled="ro.zhuangtai" v-model="ruleForm.zhuangtai" placeholder="请选择状态" >
						<el-option
							v-for="(item,index) in zhuangtaiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="状态" prop="zhuangtai" >
					<el-input v-model="ruleForm.zhuangtai"
						placeholder="状态" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="发现地址" prop="faxiandizhi" >
					<el-input v-model="ruleForm.faxiandizhi" placeholder="发现地址" clearable  :readonly="ro.faxiandizhi"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="发现地址" prop="faxiandizhi" >
					<el-input v-model="ruleForm.faxiandizhi" placeholder="发现地址" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="发现时间" prop="faxianshijian" >
					<el-date-picker
						value-format="yyyy-MM-dd HH:mm:ss"
						v-model="ruleForm.faxianshijian" 
						type="datetime"
						:readonly="ro.faxianshijian"
						placeholder="发现时间"
					></el-date-picker>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.faxianshijian" label="发现时间" prop="faxianshijian" >
					<el-input v-model="ruleForm.faxianshijian" placeholder="发现时间" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.chongwutupian" label="宠物图片" prop="chongwutupian" >
					<file-upload
						tip="点击上传宠物图片"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.chongwutupian?ruleForm.chongwutupian:''"
						@change="chongwutupianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.chongwutupian" label="宠物图片" prop="chongwutupian" >
					<img v-if="ruleForm.chongwutupian.substring(0,4)=='http'&&ruleForm.chongwutupian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.chongwutupian" width="100" height="100">
					<img v-else-if="ruleForm.chongwutupian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.chongwutupian.split(',')[0]" width="100" height="100">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.chongwutupian.split(',')" :src="$base.url+item" width="100" height="100">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="宠物年龄" prop="chongwunianling" >
					<el-input v-model="ruleForm.chongwunianling" placeholder="宠物年龄" clearable  :readonly="ro.chongwunianling"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="宠物年龄" prop="chongwunianling" >
					<el-input v-model="ruleForm.chongwunianling" placeholder="宠物年龄" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="宠物性情" prop="chongwuxingqing" >
					<el-input v-model="ruleForm.chongwuxingqing" placeholder="宠物性情" clearable  :readonly="ro.chongwuxingqing"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="宠物性情" prop="chongwuxingqing" >
					<el-input v-model="ruleForm.chongwuxingqing" placeholder="宠物性情" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="生活习性" prop="shenghuoxixing" >
					<el-input v-model="ruleForm.shenghuoxixing" placeholder="生活习性" clearable  :readonly="ro.shenghuoxixing"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="生活习性" prop="shenghuoxixing" >
					<el-input v-model="ruleForm.shenghuoxixing" placeholder="生活习性" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="饲养方式" prop="siyangfangshi" >
					<el-input v-model="ruleForm.siyangfangshi" placeholder="饲养方式" clearable  :readonly="ro.siyangfangshi"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="饲养方式" prop="siyangfangshi" >
					<el-input v-model="ruleForm.siyangfangshi" placeholder="饲养方式" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item v-if="type!='info'"  label="宠物详情" prop="chongwuxiangqing" >
				<editor 
					style="min-width: 200px; max-width: 600px;"
					v-model="ruleForm.chongwuxiangqing" 
					class="editor"
					myQuillEditor="chongwuxiangqing"
					action="file/upload">
				</editor>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.chongwuxiangqing" label="宠物详情" prop="chongwuxiangqing" >
				<span class="text ql-snow ql-editor" v-html="ruleForm.chongwuxiangqing"></span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-xihuan"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
				ro:{
					chongwunicheng : false,
					chongwufenlei : false,
					shentizhuangkuang : false,
					chongwuxingbie : false,
					zhuangtai : false,
					faxiandizhi : false,
					faxianshijian : false,
					chongwutupian : false,
					chongwunianling : false,
					chongwuxingqing : false,
					shenghuoxixing : false,
					siyangfangshi : false,
					chongwuxiangqing : false,
					clicktime : false,
					discussnum : false,
					storeupnum : false,
				},
			
				ruleForm: {
					chongwunicheng: '',
					chongwufenlei: '',
					shentizhuangkuang: '',
					chongwuxingbie: '',
					zhuangtai: '待领养',
					faxiandizhi: '',
					faxianshijian: '',
					chongwutupian: '',
					chongwunianling: '',
					chongwuxingqing: '',
					shenghuoxixing: '',
					siyangfangshi: '',
					chongwuxiangqing: '',
					clicktime: '',
				},
				chongwufenleiOptions: [],
				shentizhuangkuangOptions: [],
				chongwuxingbieOptions: [],
				zhuangtaiOptions: [],

				rules: {
					chongwunicheng: [
					],
					chongwufenlei: [
					],
					shentizhuangkuang: [
					],
					chongwuxingbie: [
					],
					zhuangtai: [
					],
					faxiandizhi: [
					],
					faxianshijian: [
					],
					chongwutupian: [
					],
					chongwunianling: [
					],
					chongwuxingqing: [
					],
					shenghuoxixing: [
					],
					siyangfangshi: [
					],
					chongwuxiangqing: [
					],
					clicktime: [
					],
					discussnum: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					storeupnum: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
				},
			};
		},
		props: ["parent"],
		computed: {



		},
		components: {
		},
		created() {
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
					for (var o in obj){
						if(o=='chongwunicheng'){
							this.ruleForm.chongwunicheng = obj[o];
							this.ro.chongwunicheng = true;
							continue;
						}
						if(o=='chongwufenlei'){
							this.ruleForm.chongwufenlei = obj[o];
							this.ro.chongwufenlei = true;
							continue;
						}
						if(o=='shentizhuangkuang'){
							this.ruleForm.shentizhuangkuang = obj[o];
							this.ro.shentizhuangkuang = true;
							continue;
						}
						if(o=='chongwuxingbie'){
							this.ruleForm.chongwuxingbie = obj[o];
							this.ro.chongwuxingbie = true;
							continue;
						}
						if(o=='zhuangtai'){
							this.ruleForm.zhuangtai = obj[o];
							this.ro.zhuangtai = true;
							continue;
						}
						if(o=='faxiandizhi'){
							this.ruleForm.faxiandizhi = obj[o];
							this.ro.faxiandizhi = true;
							continue;
						}
						if(o=='faxianshijian'){
							this.ruleForm.faxianshijian = obj[o];
							this.ro.faxianshijian = true;
							continue;
						}
						if(o=='chongwutupian'){
							this.ruleForm.chongwutupian = obj[o];
							this.ro.chongwutupian = true;
							continue;
						}
						if(o=='chongwunianling'){
							this.ruleForm.chongwunianling = obj[o];
							this.ro.chongwunianling = true;
							continue;
						}
						if(o=='chongwuxingqing'){
							this.ruleForm.chongwuxingqing = obj[o];
							this.ro.chongwuxingqing = true;
							continue;
						}
						if(o=='shenghuoxixing'){
							this.ruleForm.shenghuoxixing = obj[o];
							this.ro.shenghuoxixing = true;
							continue;
						}
						if(o=='siyangfangshi'){
							this.ruleForm.siyangfangshi = obj[o];
							this.ro.siyangfangshi = true;
							continue;
						}
						if(o=='chongwuxiangqing'){
							this.ruleForm.chongwuxiangqing = obj[o];
							this.ro.chongwuxiangqing = true;
							continue;
						}
						if(o=='clicktime'){
							this.ruleForm.clicktime = obj[o];
							this.ro.clicktime = true;
							continue;
						}
						if(o=='discussnum'){
							this.ruleForm.discussnum = obj[o];
							this.ro.discussnum = true;
							continue;
						}
						if(o=='storeupnum'){
							this.ruleForm.storeupnum = obj[o];
							this.ro.storeupnum = true;
							continue;
						}
					}
					this.ruleForm.zhuangtai = '待领养'; 				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
					} else {
						this.$message.error(data.msg);
					}
				});
				this.$http({
					url: `option/chongwufenlei/chongwufenlei`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.chongwufenleiOptions = data.data;
					} else {
						this.$message.error(data.msg);
					}
				});
				this.shentizhuangkuangOptions = "健康,良好,欠佳".split(',')
				this.chongwuxingbieOptions = "公,母".split(',')
				this.zhuangtaiOptions = "已领养,待领养".split(',')
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `dongwuzhongxin/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
						this.ruleForm.chongwuxiangqing = this.ruleForm.chongwuxiangqing.replace(reg,'../../../springbooth8zy2j87/upload');
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.chongwutupian!=null) {
						this.ruleForm.chongwutupian = this.ruleForm.chongwutupian.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
							}
							
							await this.$http({
								url: `dongwuzhongxin/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.dongwuzhongxinCrossAddOrUpdateFlag = false;
											this.parent.search();
											this.parent.contentStyleChange();
										}
									});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.dongwuzhongxinCrossAddOrUpdateFlag = false;
				this.parent.contentStyleChange();
			},
			chongwutupianUploadChange(fileUrls) {
				this.ruleForm.chongwutupian = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		border-radius: 10px;
		padding: 30px 80px;
		margin: 10px 0 0 auto;
		background: none;
		width: calc(100% - 40px);
		font-size: 15px;
	}
	.add-update-preview {
		padding: 0 40% 0 0;
		border-color: #eee;
		border-width: 0px 0 0;
		border-style: solid;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		border: 0px solid #eee;
		padding: 0;
		margin: 0 0 20px 0;
		display: inline-block;
		width: 100%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 600;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	.add-update-preview .el-form-item span.text {
		padding: 0 10px;
		color: #333;
		background: none;
		font-weight: 500;
		display: inline-block;
		font-size: 16px;
		line-height: 40px;
		min-width: 50%;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #000;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #000;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 12px;
		color: #000;
		width: 100%;
		font-size: 16px;
		min-width: 50%;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 0 10px 0 30px;
		color: #000;
		background: #fff;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 0px;
		padding: 0 12px;
		color: #666;
		background: #eee;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 20px;
		margin: 0 20px 0 0;
		color: #666;
		background: #fff;
		width: auto;
		font-size: 16px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #666;
			display: none;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		padding: 0 20px;
		margin: 0 20px 0 0;
		color: #666;
		background: #fff;
		width: auto;
		font-size: 16px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #666;
			display: none;
			font-size: 16px;
			height: 34px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 1px solid #E8E8E8;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 20px;
		margin: 0 20px 0 0;
		outline: none;
		color: #999;
		background: #eee;
		width: auto;
		font-size: 16px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 34px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 90px;
		font-size: 34px;
		line-height: 90px;
		text-align: center;
		height: 90px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 90px;
		font-size: 34px;
		line-height: 90px;
		text-align: center;
		height: 90px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 1px solid #E8E8E8;
		cursor: pointer;
		border-radius: 0px;
		color: #666;
		background: #fff;
		width: 90px;
		font-size: 34px;
		line-height: 90px;
		text-align: center;
		height: 90px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #666;
		font-size: 15px;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #E8E8E8;
		border-radius: 0px;
		padding: 12px;
		color: #666;
		background: #fff;
		width: 100%;
		font-size: 14px;
		min-width: 400px;
		height: 120px;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
				border: 1px solid #E8E8E8;
				cursor: not-allowed;
				border-radius: 0px;
				padding: 12px;
				color: #666;
				background: #eee;
				width: 100%;
				font-size: 14px;
				height: 120px;
			}
	.add-update-preview .el-form-item.btn {
		padding: 0;
		margin: 20px 0 0;
		.btn1 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #157ed2;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #59b5ff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 34px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #50adfd;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #3bc1ff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #70ecff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
</style>
