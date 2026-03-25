import service from '@/utils/request'

export const useJobApplicationApi = (id: number) => {
	return service.get('/web/jobApplication/' + id)
}

export const useJobApplicationSubmitApi = (dataForm: any) => {
	if (dataForm.id) {
		return service.put('/web/jobApplication', dataForm)
	} else {
		return service.post('/web/jobApplication', dataForm)
	}
}