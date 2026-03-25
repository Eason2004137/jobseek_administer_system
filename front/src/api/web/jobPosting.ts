import service from '@/utils/request'

export const useJobPostingApi = (id: number) => {
	return service.get('/web/jobPosting/' + id)
}

export const useJobPostingSubmitApi = (dataForm: any) => {
	if (dataForm.id) {
		return service.put('/web/jobPosting', dataForm)
	} else {
		return service.post('/web/jobPosting', dataForm)
	}
}