function cadastrarAtividade(){
    let atividade = $("#atividade").val();
    let data = $("#data").val();
    $.ajax({
        url: "/cadastrar",
        method: "post",
        data: {
            atividade: atividade,
            data: data
        },
        success: function(data){
            $("#activity-container").append(data);
        },
        error: function(){
            alert("deu ruim");
        }
    });
}
$("#btSalvar").click(cadastrarAtividade);

function removerAtividade(element) {
    let id = element.dataset.codigo;

    $.ajax({
        url: "/deletarAtividade",
        method: 'post',
        data: {
            id : id
        },
        success: function(data) {
            if(data){
                alert(data.mensagem);
                $("#a" + id).remove();
            }
        },
        error: function() {
            alert("Erro ao remover a atividade");
        }
    });
}

$('.form-check-input').change(function() {
    let id = $(this).data('codigo');
    let concluida = $(this).is(':checked');

    $.ajax({
        url: "/atualizarAtividade",
        method: "POST",
        data: {
            id: id,
            concluida: concluida
        },
        success: function(data) {
            if(data){
                alert(data.mensagem);
            }
        },
        error: function() {
            alert("Erro ao atualizar a atividade");
        }
    });
});


