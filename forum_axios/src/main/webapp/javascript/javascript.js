function cadastrar(e) {
    if(e) e.preventDefault(); 

    iniciarAnimacao();

    const nomeStr = document.forms["formeCadastro"].nomeUsuario.value;
    const emailStr = document.forms["formeCadastro"].email.value;
    const senhatr = document.forms["formeCadastro"].senha.value;
    const confirmarSenhaStr = document.forms["formeCadastro"].confirmarSenha.value;

    const regexEmail = /^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/;

    if (!regexEmail.test(emailStr)) {
        paraAnimacao()
        Swal.fire({ icon: 'error', title: 'Erro!', text: "E-mail inválido" });
        return;
    }

    if (nomeStr.trim() === "" || emailStr.trim() === "" ||
        senhatr.trim() === "" || confirmarSenhaStr.trim() === "") {
        paraAnimacao();
        Swal.fire({ icon: 'error', title: 'Erro!', text: "Campos vazios" });
        return;
    }

    if (senhatr !== confirmarSenhaStr) {
        paraAnimacao();
        Swal.fire({ icon: 'error', title: 'Erro!', text: "Senhas não conferem" });
        return;
    }

    if (!validarSenha(senhatr)) {
        paraAnimacao();
        return;
    }


    var xmlHTTP = new XMLHttpRequest();
    var url = "/forum_axios/indexControle?acao=inserir";
    xmlHTTP.open("POST", url, true);

    xmlHTTP.onreadystatechange = function() {
        if (xmlHTTP.readyState === 4) {
            paraAnimacao(); 
            if (xmlHTTP.status >= 200 && xmlHTTP.status < 300) {
                Swal.fire({ 
					 text: xmlHTTP.responseText
				  });
            } else {
                Swal.fire({ 
					title: 'Erro!',
					 text: xmlHTTP.responseText
				  });
            }
        }
    };

    const parametros = "nomeUsuario=" + encodeURIComponent(nomeStr) +
                       "&email=" + encodeURIComponent(emailStr) +
                       "&senha=" + encodeURIComponent(senhatr) +
                       "&confirmarSenha=" + encodeURIComponent(confirmarSenhaStr);

    xmlHTTP.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
    xmlHTTP.send(parametros);
}

function iniciarAnimacao() {
    document.getElementById("spinner").style.display = "inline-block";
}

function paraAnimacao() {
    document.getElementById("spinner").style.display = "none";
}

function validarSenha(senhatr) {
    const fraca = senhatr.length < 6 || !/[A-Z]/.test(senhatr) ||
                  !/[!@#$%^&*(),.?":{}|<>]/.test(senhatr) || !/[0-9]/.test(senhatr);

    if (fraca) {
        Swal.fire({
            icon: 'error',
            title: 'Erro!',
            text: 'Senha fraca. Use caracteres especiais e números.'
        });
        return false;
    }
    return true;
}
