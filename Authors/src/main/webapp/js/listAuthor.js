/**
 * 
 */
document.getElementById("button").addEventListener("click", fetchData);	

function listAuthor( auth){
	const divId = document.getElementById("AuthorInfo");
	const text = auth.completeName + ', ' + auth.yearBorn + ' : ' + auth.yearDeath;
	divId.textContent = text;
}
async function fetchData() {
	const authorNumber= document.getElementById("authorId").value;
	try {
		const url = 'http://localhost:8080/Authors/rest/author/'+authorNumber;
		const response = await fetch(url);
		if( response.status == 200){
			const data = await response.json();
			listAuthor(data);
		}
		else{
			const divId = document.getElementById("AuthorInfo");
			divId.textContent = 'Author '+ authorNumber + ' not found';	
		}

	} catch (error) {
		console.error('Error fetching data:', error);
	}
}

