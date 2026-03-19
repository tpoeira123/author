/** 
 * Código JavaScript para início do exercício da Atividade 6: Prática: Construção Dinâmica de páginas HTML
 * 
 */


/** 
 * 
 * Esta função cria uma sequência de estrelas coloridas seguido de um número
 * 
<div class="rate">
  <span class="star">★</span>
  <span class="star">★</span>
  <span class="star">★</span>
  <span class="star">★</span>
  <span class="star yellowstar">★</span>
</div> 

*/

function createStars(rating, number) {
  const div = document.createElement("DIV")

  // Completar o código aqui.

  return div
}

/*** 
 * Esta função cria um elemento com esta estrutura:
 * 
  <li>
    <DIV class="bookbox">
      <img src="https://covers.openlibrary.org/b/id/11153217-L.jpg">
      <DIV>
        <h2>Será que os Androides Sonham com Ovelhas Elétricas?</h2>
        <h3>Philip K. Dick</h3>
        <div>
          <span class="star yellowstar">★</span>
          <span class="star yellowstar">★</span>
          <span class="star yellowstar">★</span>
          <span class="star yellowstar">★</span>
          <span class="star">★</span>
          <span>(300)</span>
        </div>
      </DIV>
    </DIV>
  </li>

*/



function createBookBox(book) {
  const li = document.createElement("LI")

  // Complementar o código aqui

  return li
}

/** 
 * Esta função carrega a informação dos livros e cria os elementos HTML correspondentes
 */
function loadAndFillBooks() {

  // Complementar o código aqui.

}

window.onload = () => { 
  loadAndFillBooks() 
}

