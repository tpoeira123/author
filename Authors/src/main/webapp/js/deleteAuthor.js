document.getElementById("button").addEventListener("click", fetchData);	

function showResult( message){
	const divId = document.getElementById("OpResult");
	divId.textContent = message;
}
async function fetchData() {
	const authorNumber= document.getElementById("authorId").value;
	const url = 'http://localhost:8080/Authors/rest/author/'+authorNumber;
	try {
		const response = await fetch(url,{method:"DELETE"});
		if(!response.ok && response.status != 404) {
		      throw new Error(`Response status: ${response.status}`);
		}
		if((response.status == 404))
			message = 'author ' + authorNumber +' not found';
		else 
			message = 'author ' + authorNumber +' deleted';
		showResult(message);
	} catch (error) {
		console.error('Error fetching data:', error);
	}
}
