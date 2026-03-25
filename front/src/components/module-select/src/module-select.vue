<template>
	<el-select :modelValue="modelValue" @update:modelValue="emit('update:modelValue', $event)" placeholder="请选择" clearable>
		<el-option v-for="item in dataList" :label="getSelectText(item)" :value="getSelectKey(item)" :key="getSelectKey(item)"></el-option>
	</el-select>
</template>

<script setup lang="ts">
import service from '@/utils/request'
import { onMounted, ref } from 'vue'
const dataList = ref<any[]>([])
const emit = defineEmits(['update:modelValue'])
const props = defineProps({
	modelValue: {
		type: [Number, String]
	},
	titleName: {
		type: String,
		default: 'title'
	},
	url: {
		type: String,
		required: true
	},
	optionKey: {
		type: String,
		default: 'id'
	}
})
const getModuleList = () => {
	service.get(props.url).then(res => {
		dataList.value = res.data
	})
}
const getSelectText = (item: any) => {
	return props.titleName ? item[props.titleName] : item.title
}
const getSelectKey = (item: any) => {
	return props.optionKey ? item[props.optionKey] : item.id
}
onMounted(() => {
	getModuleList()
})
</script>

<style scoped></style>
