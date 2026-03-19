document.getElementById("button1").addEventListener("click", fetchData);	
document.getElementById("button2").addEventListener("click", updateData);	

async function fetchData() {
	const authorNumber= document.getElementById("authorId").value;
	try {
		const url = 'http://localhost:8080/Authors/rest/author/'+authorNumber;

		const response = await fetch(url);

		if (response.status == 200){
			const data = await response.json();
			showAuthorData(data);
		}
		else{
			if( response.status == 404 )
			       msg = 'author ' + authorNumber +' not found';
			else {
				msg = 'error in retrieving author ' + authorNumber;
			} 
			const result = document.getElementById("OpResult");
			result.innerHTML = msg;		
		}
		
	} catch (error) {
		console.error('Error fetching data:', error);
	}
}

function showAuthorData(author){
	document.getElementById("authorFirstName").value = author.firstName;
	document.getElementById("authorMiddleName").value= author.middleName;
	document.getElementById("authorLastName").value= author.lastName;
    document.getElementById("authorYearBorn").value= author.yearBorn;
	document.getElementById("authorYearDeath").value= author.yearDeath;
}

async function updateData() {
		const formData = {
			firstName:document.getElementById("authorFirstName").value,
			middleName:document.getElementById("authorMiddleName").value,
			lastName:document.getElementById("authorLastName").value,
			yearBorn:document.getElementById("authorYearBorn").value,
			yearDeath:document.getElementById("authorYearDeath").value
		}
		const authorNumber= document.getElementById("authorId").value;
		const url = 'http://localhost:8080/Authors/rest/author/'+authorNumber;
		try {
			response = await fetch(url,
				{ method:"PUT",
				  headers:{"Content-type":"application/json"},
				  body:JSON.stringify(formData)
				}
			);
			if (response.status == 204){
				msg = 'author ' + authorNumber + ' updated';
			}
			else{
				msg = 'error in updating author ' + authorNumber;
			}
			const result = document.getElementById("OpResult");
			result.innerHTML = msg;
		} catch (error) {
			console.error('Error fetching reply:', error);
		}
}