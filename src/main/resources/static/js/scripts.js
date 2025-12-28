function actorSelected(actorSelected){
    let index = actorSelected.selectedIndex;
    let option = actorSelected.options[index];

    let id = option.value;
    let name = option.text;
    let image = option.dataset.url;

    option.disabled = "disabled";

    actorSelected.selectedIndex = 0;

    actorRender(id, name, image);

    let ids = $("#ids").val();
    
    if(ids === ""){
        $("#ids").val(id);
    } else {
        $("#ids").val(ids + "," + id);
    }
}

function actorRender(id, name, image) {
    const htmlString = `
    <div class="card col-md-3 m-2" style="width: 10rem">
        <img src="${image}" alt="${name}" class="card-img-top">
        <div class="card-body">
            <span class="card-text">${name}</span>
        </div>
        <button
            type="button"
            class="btn btn-danger"
            data-id="${id}"
            onclick="removeActor(this)">
            Close
        </button>
    </div>`;

    $("#actors_container").append(htmlString);
}

function removeActor(btn){
    let id = btn.dataset.id;
    let node = btn.parentElement.parentElement;
    let arraysIds = $("#ids").val().split(",").filter(actorId => actorId != id);

    $("#ids").val(arraysIds.join(","));

    $("#actors option[value='" + id + "']").prop("disabled", false);

    $(node).remove();
}

function removeActor(btn) {
    const id = btn.dataset.id;

    // ✅ Delete only the corresponding card
    const card = btn.closest(".card");

    // ✅ Handling hidden input correctly
    const current = $("#ids").val();
    const arrayIds = current
        ? current.split(",").filter(actorId => actorId !== id)
        : [];

    $("#ids").val(arrayIds.join(","));

    // ✅ Rehabilitate the option correctly
    $("#actors option[value='" + id + "']").prop("disabled", false);

    // ✅ Delete only this card
    card.remove();
}

function previewImage(){
    let reader = new FileReader();
    reader.readAsDataURL(document.getElementById("movieImage").files[0]);
    reader.onload= function(e) {
        let view = document.getElementById("previewImage");
        view.classList.remove("d-none");
        view.style.backgroundImage = 'url("' + e.target.result + '")';
    }

}
