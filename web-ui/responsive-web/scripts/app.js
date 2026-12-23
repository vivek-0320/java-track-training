import { getProducts } from "./api.js"
import { clearMessage, renderProducts, showLoading, showMessage } from "./ui.js"


let products=[]

async function loadProducts() {
    clearMessage()
    showLoading(true)
    document.querySelector('#productList').innerHTML=''

    try{
        products= await getProducts()
        renderProducts(products)
    }catch(error){
        console.error('unable to load',error)
        showMessage(`Could not load products ${error.message}, please check you internet connection`)
    }finally{
        showLoading(false)
    }
}
loadProducts()