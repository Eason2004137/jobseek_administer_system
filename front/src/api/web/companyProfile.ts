import service from '@/utils/request'

export const useCompanyProfileApi = (id: number) => {
	return service.get('/web/companyProfile/' + id)
}

export const useCompanyProfileSubmitApi = (dataForm: any) => {
	if (dataForm.id) {
		return service.put('/web/companyProfile', dataForm)
	} else {
		return service.post('/web/companyProfile', dataForm)
	}
}