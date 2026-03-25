<template>
	<el-dialog v-model="visible" :title="!dataForm.id ? '新增' : '修改'" :close-on-click-modal="false">
		<el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="100px" @keyup.enter="submitHandle()">
	    				<el-form-item label="主键ID" prop="id">
					<el-input v-model="dataForm.id" placeholder="主键ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的企业用户ID" prop="companyId">
					<el-input v-model="dataForm.companyId" placeholder="关联的企业用户ID"></el-input>
				</el-form-item>
				<el-form-item label="职位名称" prop="jobTitle">
					<el-input v-model="dataForm.jobTitle" placeholder="职位名称"></el-input>
				</el-form-item>
				<el-form-item label="职位描述" prop="jobDescription">
					<el-input v-model="dataForm.jobDescription" placeholder="职位描述"></el-input>
				</el-form-item>
				<el-form-item label="职位要求" prop="requirements">
					<el-input v-model="dataForm.requirements" placeholder="职位要求"></el-input>
				</el-form-item>
				<el-form-item label="薪资范围" prop="salaryRange">
					<el-input v-model="dataForm.salaryRange" placeholder="薪资范围"></el-input>
				</el-form-item>
				<el-form-item label="工作地点" prop="workLocation">
					<el-input v-model="dataForm.workLocation" placeholder="工作地点"></el-input>
				</el-form-item>
				<el-form-item label="状态(1-发布中 2-已下架 3-已招满)" prop="status">
					<el-input v-model="dataForm.status" placeholder="状态(1-发布中 2-已下架 3-已招满)"></el-input>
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
import { useJobPostingApi, useJobPostingSubmitApi } from '@/api/web/jobPosting'

const emit = defineEmits(['refreshDataList'])

const visible = ref(false)
const dataFormRef = ref()

const dataForm = reactive({
	id: '',
	companyId: '',
	jobTitle: '',
	jobDescription: '',
	requirements: '',
	salaryRange: '',
	workLocation: '',
	status: '',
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
		getJobPosting(id)
	}
}

const getJobPosting = (id: number) => {
	useJobPostingApi(id).then(res => {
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

		useJobPostingSubmitApi(dataForm).then(() => {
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
