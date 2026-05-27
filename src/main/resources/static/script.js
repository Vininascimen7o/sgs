function cadastrar() {
    const dados = {
        solicitante: {
            id: Number(document.getElementById("solicitanteId").value)
        },
        categoria: {
            id: Number(document.getElementById("categoriaId").value)
        },
        descricao: document.getElementById("descricao").value,
        valor: Number(document.getElementById("valor").value),
        dataSolicitacao: new Date().toISOString().split("T")[0]
    };

    fetch("/solicitacoes", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(dados)
    })
            .then(async res => {
                if (!res.ok) {
                    const erro = await res.json();

                    // tenta pegar mensagem do backend
                    let mensagem = "Erro ao cadastrar";

                    if (erro.message) {
                        mensagem = erro.message;
                    }

                    alert(mensagem);
                    throw new Error(mensagem);
                }

                return res.json();
            })
            .then(() => {
                alert("Solicitação cadastrada com sucesso!");
                listar();
            })
            .catch(error => {
                console.error("Erro:", error);
            });
}

function listar() {
    fetch("/solicitacoes")
            .then(res => res.json())
            .then(lista => {
                const tabela = document.getElementById("tabela");
                tabela.innerHTML = "";

                lista.forEach(s => {
                    const linha = document.createElement("tr");

                    linha.innerHTML = `
                    <td>${s.id}</td>
                    <td>${s.solicitante.nome}</td>
                    <td>${s.categoria.nome}</td>
                    <td>${s.descricao}</td>
                    <td>R$ ${s.valor}</td>
                    <td>${new Date(s.dataSolicitacao).toLocaleDateString('pt-BR')}</td>
                    <td>${s.status}</td>
                    <td>
                        <select id="status-${s.id}">
                            <option value="LIBERADO">LIBERADO</option>
                            <option value="APROVADO">APROVADO</option>
                            <option value="REJEITADO">REJEITADO</option>
                            <option value="CANCELADO">CANCELADO</option>
                        </select>
                        <button onclick="alterarStatus(${s.id})">Alterar</button>
                        <button onclick="deletar(${s.id})">Excluir</button>
                    </td>
                `;

                    tabela.appendChild(linha);
                });
            });
}

function alterarStatus(id) {
    const status = document.getElementById(`status-${id}`).value;

    fetch(`/solicitacoes/${id}/status?status=${status}`, {
        method: "PUT"
    })
            .then(res => {
                if (!res.ok) {
                    alert("Transição de status inválida!");
                    return;
                }

                alert("Status atualizado!");
                listar();
            });
}

function deletar(id) {

    if (!confirm("Deseja realmente excluir esta solicitacao?")) {
        return;
    }

    fetch(`/solicitacoes/${id}`, {
        method: "DELETE"
    })
            .then(res => {
                if (!res.ok) {
                    return res.json().then(erro => {
                        alert(erro.message);
                        throw new Error(erro.message);
                    });
                }

                alert("Solicitação excluída!");
                listar();
            })
            .catch(error => {
                console.error("Erro:", error);
            });
}