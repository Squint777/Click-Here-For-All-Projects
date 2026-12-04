
let savedValue = 0;
let save = document.getElementById(`save`);
let add = document.getElementById(`addition`);
let sub = document.getElementById(`subtraction`);
let load = document.getElementById(`load`);
let reset = document.getElementById(`reset`);
let counter = document.getElementById(`counter`);

add.addEventListener("click", function(){
    let temp = Number(counter.innerHTML);
    temp += 1;
    counter.innerHTML = temp.toString();
});

sub.addEventListener("click", function(){
    let temp = Number(counter.innerHTML);
    temp -= 1;
    counter.innerHTML = temp.toString();
});

reset.addEventListener("click", function(){
    counter.innerHTML = "0";
});

load.addEventListener("click", function(){
    counter.innerHTML = savedValue.toString();
});

save.addEventListener("click", function(){
    savedValue= Number(counter.innerHTML);
});
