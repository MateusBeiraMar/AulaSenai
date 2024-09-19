function calcularIMC(){
    let altura = $("#altura").val();
    let peso = $("#peso").val();


    $.ajax({
        url: "/",
        method: "POST",
        data: {
            altura: altura,
            peso: peso
        },
        success: function(resposta){
            $(".d-none").removeClass("d-none");
            $("#imc").text(resposta.imc);
            $("#classificacao").text(resposta.classificacao);
        },
        error: function(){
            alert("Deu ruim!!");
        }
    });
}
$("#btnCalcular").click(calcularIMC);

$("#teste").click(function(){
    $(".container").html('<h1 class="text-center">TESTE<h/h1>');
});

$("#sorteador").click(function(){
   $.ajax({
        url: "/sorteador",
        method: "GET",
        success: function(resposta){
            $("#mainContainer").html(resposta);
            $("#btnSortear").click(realizarSorteio);
        },
        error: function(){
            alert("Deu ruim!");
        }
   })
});

function realizarSorteio() {
    // Obtém os valores dos campos e converte para número
    let qtd = $("#quantidade").val();
    let min = $("#minimo").val();
    let max = $("#maximo").val();

    // Função de validação
    function validarCampos(qtd, min, max) {
        // Verificar se os valores são números e não estão vazios
        if (isNaN(qtd) || isNaN(min) || isNaN(max) || qtd <= 0 || min > max) {
            alert("Por favor, preencha todos os campos com números válidos. A quantidade deve ser positiva e o valor mínimo deve ser menor ou igual ao valor máximo.");
            return false;
        }
        return true;
    }

    // Validação
    if (!validarCampos(qtd, min, max)) {
        return; // Se a validação falhar, não prossegue com a chamada AJAX
    }

    // Se a validação passar, realiza a chamada AJAX
    $.ajax({
        url: "/sorteador",
        method: "POST",
        data: {
            qtd: qtd,
            min: min,
            max: max
        },
        success: function(resposta) {
            $("table").remove();
            $("#mainContainer").append(resposta); // Corrigido para usar o seletor correto
        },
        error: function() {
            alert("Deu ruim!!");
        }
    });
}



