<template>
	<el-card>
		<el-form :inline="true" :model="state.queryForm" @keyup.enter="getDataList()">
					<el-form-item>
				<el-button @click="getDataList()">查询</el-button>
			</el-form-item>
			<el-form-item>
				<el-button v-auth="'web:interviewNotice:save'" type="primary" @click="addOrUpdateHandle()">新增</el-button>
			</el-form-item>
			<el-form-item>
				<el-button v-auth="'web:interviewNotice:delete'" type="danger" @click="deleteBatchHandle()">删除</el-button>
			</el-form-item>
		</el-form>
		<el-table v-loading="state.dataListLoading" :data="state.dataList" border style="width: 100%" @selection-change="selectionChangeHandle">
			<el-table-column type="selection" header-align="center" align="center" width="50"></el-table-column>
		  <el-table-column prop="id" label="主键ID" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="applicationId" label="关联的投递记录ID" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="interviewTime" label="面试时间" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="interviewLocation" label="面试地点" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="interviewerName" label="面试官姓名" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="interviewerContact" label="面试官联系方式" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="noticeStatus" label="通知状态(0-未发送 1-已发送 2-已确认 3-已拒绝)" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="noticeContent" label="通知内容" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="createTime" label="创建时间" header-align="center" align="center"></el-table-column>
			<el-table-column label="操作" fixed="right" header-align="center" align="center" width="150">
				<template #default="scope">
					<el-button v-auth="'web:interviewNotice:update'" type="primary" link @click="addOrUpdateHandle(scope.row.id)">修改</el-button>
					<el-button v-auth="'web:interviewNotice:delete'" type="primary" link @click="deleteBatchHandle(scope.row.id)">删除</el-button>
				</template>
			</el-table-column>
		</el-table>
		<el-pagination
			:current-page="state.page"
			:page-sizes="state.pageSizes"
			:page-size="state.limit"
			:total="state.total"
			layout="total, sizes, prev, pager, next, jumper"
			@size-change="sizeChangeHandle"
			@current-change="currentChangeHandle"
		>
		</el-pagination>

		<!-- 弹窗, 新增 / 修改 -->
		<add-or-update ref="addOrUpdateRef" @refreshDataList="getDataList"></add-or-update>
	</el-card>
</template>

<script setup lang="ts" name="WebInterviewNoticeIndex">
import { useCrud } from '@/hooks'
import { reactive, ref } from 'vue'
import AddOrUpdate from './add-or-update.vue'
import { IHooksOptions } from '@/hooks/interface'

const state: IHooksOptions = reactive({
	dataListUrl: '/web/interviewNotice/page',
	deleteUrl: '/web/interviewNotice',
	queryForm: {
	}
})

const addOrUpdateRef = ref()
const addOrUpdateHandle = (id?: number) => {
	addOrUpdateRef.value.init(id)
}

const { getDataList, selectionChangeHandle, sizeChangeHandle, currentChangeHandle, deleteBatchHandle } = useCrud(state)
</script>
