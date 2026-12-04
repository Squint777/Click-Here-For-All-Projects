
const btns = document.querySelectorAll("button")
const pages = document.querySelectorAll(".page")

btns.forEach(btn =>{
    btn.addEventListener("click", () => {
        const target = document.getElementById(`${btn.classList[1]}`)
        pages.forEach(page=>{
            page.classList.remove("active")
        })
        target.style.display
    })
})