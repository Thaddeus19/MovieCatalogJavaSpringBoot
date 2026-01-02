function actorSelected(select) {
    const option = select.options[select.selectedIndex];
    const id = option.value;

    // placeholder or invalid selection
    if (!id) return;

    const name = option.text;
    const image = option.dataset.url;

    // avoid duplicates
    if (document.querySelector(`#actorIds_hidden input[value="${id}"]`)) {
        // reset placeholder
        select.selectedIndex = 0;
        return;
    }

    // create hidden input so that Spring binds actorIds
    const hidden = document.createElement("input");
    hidden.type = "hidden";
    hidden.name = "actorIds";   // <-- key for List<Long> in MovieForm
    hidden.value = id;
    document.getElementById("actorIds_hidden").appendChild(hidden);

    // visual render
    actorRender(id, name, image);

    // disble to avoid re-selection
    option.disabled = true;

    // reset dropdown
    select.selectedIndex = 0;
}


function actorRender(id, name, image) {
    const htmlString = `
    <div class="card col-md-3 m-2" id="actor-card-${id}" style="width: 10rem">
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

function removeActor(btn) {
    const id = btn.dataset.id;

    // remove hidden input
    const hidden = document.querySelector(
        `#actorIds_hidden input[name="actorIds"][value="${id}"]`
    );
    if (hidden) hidden.remove();

    // re-enable option
    const select = document.getElementById("actorsSelect");
    const option = Array.from(select.options).find(o => o.value === String(id));
    if (option) option.disabled = false;

    // remove card
    const card = document.getElementById(`actor-card-${id}`);
    if (card) card.remove();
}

function previewImage() {
    const input = document.getElementById("file");
    if (!input.files || !input.files[0]) return;

    let reader = new FileReader();
    reader.readAsDataURL(input.files[0]);

    reader.onload = function (e) {
        let view = document.getElementById("previewImage");
        view.classList.remove("d-none");
        view.style.backgroundImage = 'url("' + e.target.result + '")';
    }
}

document.addEventListener("DOMContentLoaded", () => {

    const container = document.getElementById("actors_container");
    const hiddenInputs = document.querySelectorAll(
        '#actorIds_hidden input[name="actorIds"]'
    );

    if (!container || hiddenInputs.length === 0) return;

    hiddenInputs.forEach(input => {
        const id = input.value;

        // buscar option correspondiente
        const option = document.querySelector(
            `#actorsSelect option[value="${id}"]`
        );

        if (!option) return;

        const name = option.text;
        const image = option.dataset.url;

        // render visual
        actorRender(id, name, image);

        // asegurar disabled
        option.disabled = true;
    });
});
