import service from '@/utils/request'

export const useInterviewNoticeApi = (id: number) => {
	return service.get('/web/interviewNotice/' + id)
}

export const useInterviewNoticeSubmitApi = (dataForm: any) => {
	if (dataForm.id) {
		return service.put('/web/interviewNotice', dataForm)
	} else {
		return service.post('/web/interviewNotice', dataForm)
	}
}