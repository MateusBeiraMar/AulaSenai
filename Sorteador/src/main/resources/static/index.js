function jogarDados(){
    let dados = $("#quatidade").val();
    let faces = $("#faces").val();

    $.ajax({
        url: "/",
        method: "POST",
        data: {
            dados: dados,
            faces: faces
        },
        success: function(response){
            $("#resultado").html(response);
        },
        error: function(){
            alert('Deu Ruim!')
        }

    })
}

$("#btJogar").click(jogarDados);