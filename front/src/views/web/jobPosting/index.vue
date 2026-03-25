<template>
	<el-card>
		<el-form :inline="true" :model="state.queryForm" @keyup.enter="getDataList()">
					<el-form-item>
				<el-button @click="getDataList()">查询</el-button>
			</el-form-item>
			<el-form-item>
				<el-button v-auth="'web:jobPosting:save'" type="primary" @click="addOrUpdateHandle()">新增</el-button>
			</el-form-item>
			<el-form-item>
				<el-button v-auth="'web:jobPosting:delete'" type="danger" @click="deleteBatchHandle()">删除</el-button>
			</el-form-item>
		</el-form>
		<el-table v-loading="state.dataListLoading" :data="state.dataList" border style="width: 100%" @selection-change="selectionChangeHandle">
			<el-table-column type="selection" header-align="center" align="center" width="50"></el-table-column>
		  <el-table-column prop="id" label="主键ID" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="companyId" label="关联的企业用户ID" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="jobTitle" label="职位名称" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="jobDescription" label="职位描述" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="requirements" label="职位要求" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="salaryRange" label="薪资范围" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="workLocation" label="工作地点" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="status" label="状态(1-发布中 2-已下架 3-已招满)" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="createTime" label="创建时间" header-align="center" align="center"></el-table-column>
		  <el-table-column prop="updateTime" label="更新时间" header-align="center" align="center"></el-table-column>
			<el-table-column label="操作" fixed="right" header-align="center" align="center" width="150">
				<template #default="scope">
					<el-button v-auth="'web:jobPosting:update'" type="primary" link @click="addOrUpdateHandle(scope.row.id)">修改</el-button>
					<el-button v-auth="'web:jobPosting:delete'" type="primary" link @click="deleteBatchHandle(scope.row.id)">删除</el-button>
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

<script setup lang="ts" name="WebJobPostingIndex">
import { useCrud } from '@/hooks'
import { reactive, ref } from 'vue'
import AddOrUpdate from './add-or-update.vue'
import { IHooksOptions } from '@/hooks/interface'

const state: IHooksOptions = reactive({
	dataListUrl: '/web/jobPosting/page',
	deleteUrl: '/web/jobPosting',
	queryForm: {
	}
})

const addOrUpdateRef = ref()
const addOrUpdateHandle = (id?: number) => {
	addOrUpdateRef.value.init(id)
}

const { getDataList, selectionChangeHandle, sizeChangeHandle, currentChangeHandle, deleteBatchHandle } = useCrud(state)
</script>
