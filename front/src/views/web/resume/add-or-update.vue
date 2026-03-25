<template>
	<el-dialog v-model="visible" :title="!dataForm.id ? '新增' : '修改'" :close-on-click-modal="false">
		<el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="100px" @keyup.enter="submitHandle()">
	    				<el-form-item label="主键ID" prop="id">
					<el-input v-model="dataForm.id" placeholder="主键ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的求职者用户ID" prop="userId">
					<el-input v-model="dataForm.userId" placeholder="关联的求职者用户ID"></el-input>
				</el-form-item>
				<el-form-item label="个人简介" prop="personalSummary">
					<el-input v-model="dataForm.personalSummary" placeholder="个人简介"></el-input>
				</el-form-item>
				<el-form-item label="教育背景(JSON格式存储)" prop="educationBackground">
					<el-input v-model="dataForm.educationBackground" placeholder="教育背景(JSON格式存储)"></el-input>
				</el-form-item>
				<el-form-item label="工作经历(JSON格式存储)" prop="workExperience">
					<el-input v-model="dataForm.workExperience" placeholder="工作经历(JSON格式存储)"></el-input>
				</el-form-item>
				<el-form-item label="技能列表" prop="skills">
					<el-input v-model="dataForm.skills" placeholder="技能列表"></el-input>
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
import { useResumeApi, useResumeSubmitApi } from '@/api/web/resume'

const emit = defineEmits(['refreshDataList'])

const visible = ref(false)
const dataFormRef = ref()

const dataForm = reactive({
	id: '',
	userId: '',
	personalSummary: '',
	educationBackground: '',
	workExperience: '',
	skills: '',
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
		getResume(id)
	}
}

const getResume = (id: number) => {
	useResumeApi(id).then(res => {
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

		useResumeSubmitApi(dataForm).then(() => {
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
