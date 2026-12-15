<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	function findPasswordForm() {
		console.log("findPasswordForm()")
		
		let form = document.find_password_form;
		if (form.a_m_id.value === '') {
			alert('Input Admin ID!!');
			form.a_m_id
		}
		
	}
</script>