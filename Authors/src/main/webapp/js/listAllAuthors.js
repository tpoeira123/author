function listAllAuthors( auth){
	const alist = document.getElementById("listAllAuthors");
	for (var j = 0; j < auth.length; j++){
		const li = document.createElement('li');
		const text = auth[j].id + ': ' + auth[j].completeName + ', ' + auth[j].yearBorn +':'+ auth[j].yearDeath;
		li.textContent = text;
		alist.appendChild(li);
	  }
}
async function fetchData() {
	try {
		const response = await fetch('http://localhost:8080/Authors/rest/author/');
		const data = await response.json();
		listAllAuthors(data);
	} catch (error) {
		console.error('Error fetching data:', error);
	}
}

window.onload = function() {
    fetchData();
};
