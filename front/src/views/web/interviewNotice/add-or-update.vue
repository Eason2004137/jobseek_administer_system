<template>
	<el-dialog v-model="visible" :title="!dataForm.id ? '新增' : '修改'" :close-on-click-modal="false">
		<el-form ref="dataFormRef" :model="dataForm" :rules="dataRules" label-width="100px" @keyup.enter="submitHandle()">
	    				<el-form-item label="主键ID" prop="id">
					<el-input v-model="dataForm.id" placeholder="主键ID"></el-input>
				</el-form-item>
				<el-form-item label="关联的投递记录ID" prop="applicationId">
					<el-input v-model="dataForm.applicationId" placeholder="关联的投递记录ID"></el-input>
				</el-form-item>
				<el-form-item label="面试时间" prop="interviewTime">
					<el-date-picker type="datetime" placeholder="面试时间" v-model="dataForm.interviewTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
				</el-form-item>
				<el-form-item label="面试地点" prop="interviewLocation">
					<el-input v-model="dataForm.interviewLocation" placeholder="面试地点"></el-input>
				</el-form-item>
				<el-form-item label="面试官姓名" prop="interviewerName">
					<el-input v-model="dataForm.interviewerName" placeholder="面试官姓名"></el-input>
				</el-form-item>
				<el-form-item label="面试官联系方式" prop="interviewerContact">
					<el-input v-model="dataForm.interviewerContact" placeholder="面试官联系方式"></el-input>
				</el-form-item>
				<el-form-item label="通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)" prop="noticeStatus">
					<el-input v-model="dataForm.noticeStatus" placeholder="通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)"></el-input>
				</el-form-item>
				<el-form-item label="通知内容" prop="noticeContent">
					<el-input v-model="dataForm.noticeContent" placeholder="通知内容"></el-input>
				</el-form-item>
				<el-form-item label="创建时间" prop="createTime">
					<el-date-picker type="datetime" placeholder="创建时间" v-model="dataForm.createTime" value-format="YYYY-MM-DD HH:mm:ss"></el-date-picker>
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
import { useInterviewNoticeApi, useInterviewNoticeSubmitApi } from '@/api/web/interviewNotice'

const emit = defineEmits(['refreshDataList'])

const visible = ref(false)
const dataFormRef = ref()

const dataForm = reactive({
	id: '',
	applicationId: '',
	interviewTime: '',
	interviewLocation: '',
	interviewerName: '',
	interviewerContact: '',
	noticeStatus: '',
	noticeContent: '',
	createTime: ''})

const init = (id?: number) => {
	visible.value = true
	dataForm.id = ''

	// 重置表单数据
	if (dataFormRef.value) {
		dataFormRef.value.resetFields()
	}

	if (id) {
		getInterviewNotice(id)
	}
}

const getInterviewNotice = (id: number) => {
	useInterviewNoticeApi(id).then(res => {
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

		useInterviewNoticeSubmitApi(dataForm).then(() => {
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
