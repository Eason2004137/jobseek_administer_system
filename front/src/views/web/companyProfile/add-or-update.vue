<template>
	<el-dialog v-model="visible" :title="!dataForm.id ? '新增' : '修改'" :close-on-click-modal="false">
		<el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="100px" @keyup.enter="submitHandle()">
	    				<el-form-item label="主键ID" prop="id">
					<el-input v-model="dataForm.id" placeholder="主键ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的企业用户ID" prop="userId">
					<el-input v-model="dataForm.userId" placeholder="关联的企业用户ID"></el-input>
				</el-form-item>
				<el-form-item label="企业名称" prop="companyName">
					<el-input v-model="dataForm.companyName" placeholder="企业名称"></el-input>
				</el-form-item>
				<el-form-item label="企业简介" prop="companyDescription">
					<el-input v-model="dataForm.companyDescription" placeholder="企业简介"></el-input>
				</el-form-item>
				<el-form-item label="所属行业" prop="industry">
					<el-input v-model="dataForm.industry" placeholder="所属行业"></el-input>
				</el-form-item>
				<el-form-item label="企业规模" prop="companySize">
					<el-input v-model="dataForm.companySize" placeholder="企业规模"></el-input>
				</el-form-item>
				<el-form-item label="企业LogoURL" prop="companyLogo">
					<el-input v-model="dataForm.companyLogo" placeholder="企业LogoURL"></el-input>
				</el-form-item>
				<el-form-item label="联系人" prop="contactPerson">
					<el-input v-model="dataForm.contactPerson" placeholder="联系人"></el-input>
				</el-form-item>
				<el-form-item label="联系电话" prop="contactPhone">
					<el-input v-model="dataForm.contactPhone" placeholder="联系电话"></el-input>
				</el-form-item>
				<el-form-item label="企业地址" prop="companyAddress">
					<el-input v-model="dataForm.companyAddress" placeholder="企业地址"></el-input>
				</el-form-item>
				<el-form-item label="创建时间" prop="createTime">
					<el-date-picker type="datetime" placeholder="创建时间" v-model="dataForm.createTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
				</el-form-item>
				<el-form-item label="更新时间" prop="updateTime">
					<el-date-picker type="datetime" placeholder="更新时间" v-model="dataForm.updateTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
				</el-form-item>
		</el-form>
		<template #footer>
			<el-button @click="visible = false">取消</el-button>
			<el-button type="primary" @click="submitHandle()">确定</el-button>
		</template>
	</el-dialog>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus/es'
import { useCompanyProfileApi, useCompanyProfileSubmitApi } from '@/api/web/companyProfile'

const emit = defineEmits(['refreshDataList'])

const visible = ref(false)
const dataFormRef = ref()

const dataForm = reactive({
	id: '',
	userId: '',
	companyName: '',
	companyDescription: '',
	industry: '',
	companySize: '',
	companyLogo: '',
	contactPerson: '',
	contactPhone: '',
	companyAddress: '',
	createTime: '',
	updateTime: ''})

const init = (id?: number) => {
	visible.value = true
	dataForm.id = ''

	// 重置表单数据
	if (dataFormRef.value) {
		dataFormRef.value.resetFields()
	}

	if (id) {
		getCompanyProfile(id)
	}
}

const getCompanyProfile = (id: number) => {
	useCompanyProfileApi(id).then(res => {
		Object.assign(dataForm, res.data)
	})
}

const dataRules = ref({
})

// 表单提交
const submitHandle = () => {
	dataFormRef.value.validate((valid: boolean) => {
		if (!valid) {
			return false
		}

		useCompanyProfileSubmitApi(dataForm).then(() => {
			ElMessage.success({
				message: '操作成功',
				duration: 500,
				onClose: () => {
					visible.value = false
					emit('refreshDataList')
				}
			})
		})
	})
}

defineExpose({
	init
})
</script>
