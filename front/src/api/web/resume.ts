import service from '@/utils/request'

export const useResumeApi = (id: number) => {
	return service.get('/web/resume/' + id)
}

export const useResumeSubmitApi = (dataForm: any) => {
	if (dataForm.id) {
		return service.put('/web/resume', dataForm)
	} else {
		return service.post('/web/resume', dataForm)
	}
}