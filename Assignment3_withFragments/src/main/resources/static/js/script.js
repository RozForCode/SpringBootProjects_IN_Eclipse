/**
 * 
 */
// get
function getBook(id) {
	if (document.getElementById("book"+id).innerHTML=="") {
		fetch('http://localhost:8080/getBook/' + id) 
		.then(book => book.json()) // JSONify the data returned
		.then(function(book) { 
			var textToDisplay="";
			// textToDisplay + = "ID: " + book.id + "<br>";
			// textToDisplay += "Title: " + book.title + "<br>";
			textToDisplay += "Author: " + book.author + "<br>";
			textToDisplay += "Publication Year: " + book.publicationYear + "<br>";
			document.getElementById("book"+id).innerHTML=textToDisplay;
		})
	} else {
		document.getElementById("book"+id).innerHTML="";
	}
}
	function submitForm() {
	    const formData = {
	        id: document.getElementById('id').value,
	        title: document.getElementById('title').value,
	        author: document.getElementById('author').value,
	        publicationYear: parseInt(document.getElementById('publicationYear').value)
	    };

	    const method = formData.id ? 'PUT' : 'POST'; 

	    fetch(`/api/v1/Books${formData.id ? `/${formData.id}` : ''}`, { 
	        method: method,
	        headers: {
	            'Content-Type': 'application/json'
	        },
	        body: JSON.stringify(formData)
	    })
	    .then(response => {
	        if (!response.ok) {
	            throw new Error('Network response was not ok');
	        }
	        return response.json(); 
	    })
	    .then(data => {
	        console.log('Success:', data);
	        window.location.reload();
	    })
	    .catch(error => {
	        console.error('Error:', error);
	    });
	}
		// delete
		function deleteBook(id) {
		            fetch(`/api/v1/Books/${id}`, {
		                method: 'DELETE'
		            })
		            .then(response => {
		                if (!response.ok) {
		                    throw new Error('Network response was not ok');
		                }
		                console.log(`Book with ID ${id} deleted`);
		                window.location.reload();
		            })
		            .catch(error => {
		                console.error('Error:', error);
		            });
		        }
		// update
		        function updateBook(id) {
		            // Fetch the book data to populate the form
		            fetch(`/api/v1/Books/${id}`)
		            .then(response => {
		                if (!response.ok) {
		                    throw new Error('Network response was not ok');
		                }
		                return response.json();
		            })
		            .then(book => {
		                // Populate the form with book data
		                document.getElementById('id').value = book.id;
		                document.getElementById('title').value = book.title;
		                document.getElementById('author').value = book.author;
		                document.getElementById('publicationYear').value = book.publicationYear;
		            })
		            .catch(error => {
		                console.error('Error:', error);
		            });
		        }

function verify() {
	var password1 = document.forms['form']['password'].value;
	var password2 = document.forms['form']['verifyPassword'].value;
	if (password1 == null || password1 == "" || password1 != password2) {
	document.getElementById("error").innerHTML = "Please check your passwords"; 
	return false;
	}
}
