<template>
	<el-dialog v-model="visible" :title="!dataForm.id ? '新增' : '修改'" :close-on-click-modal="false">
		<el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="100px" @keyup.enter="submitHandle()">
	    				<el-form-item label="主键ID" prop="id">
					<el-input v-model="dataForm.id" placeholder="主键ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的职位ID" prop="jobId">
					<el-input v-model="dataForm.jobId" placeholder="关联的职位ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的简历ID" prop="resumeId">
					<el-input v-model="dataForm.resumeId" placeholder="关联的简历ID"></el-input>
				</el-form-item>
				<el-form-item label="求职者用户ID" prop="applicantId">
					<el-input v-model="dataForm.applicantId" placeholder="求职者用户ID"></el-input>
				</el-form-item>
				<el-form-item label="投递时间" prop="applicationTime">
					<el-date-picker type="datetime" placeholder="投递时间" v-model="dataForm.applicationTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
				</el-form-item>
				<el-form-item label="投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)" prop="applicationStatus">
					<el-input v-model="dataForm.applicationStatus" placeholder="投递状态(0-待处理 1-已查看 2-已拒绝 3-面试中 4-已录用 5-已放弃)"></el-input>
				</el-form-item>
				<el-form-item label="求职信" prop="coverLetter">
					<el-input v-model="dataForm.coverLetter" placeholder="求职信"></el-input>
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
import { useJobApplicationApi, useJobApplicationSubmitApi } from '@/api/web/jobApplication'

const emit = defineEmits(['refreshDataList'])

const visible = ref(false)
const dataFormRef = ref()

const dataForm = reactive({
	id: '',
	jobId: '',
	resumeId: '',
	applicantId: '',
	applicationTime: '',
	applicationStatus: '',
	coverLetter: ''})

const init = (id?: number) => {
	visible.value = true
	dataForm.id = ''

	// 重置表单数据
	if (dataFormRef.value) {
		dataFormRef.value.resetFields()
	}

	if (id) {
		getJobApplication(id)
	}
}

const getJobApplication = (id: number) => {
	useJobApplicationApi(id).then(res => {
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

		useJobApplicationSubmitApi(dataForm).then(() => {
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
