<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
<meta charset="UTF-8">
<link rel="icon" type="image/x-icon" href="${pageContext.request.contextPath}/assets/wordblue.ico">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="${pageContext.request.contextPath}/style/style.css" rel="stylesheet">
<link href="${pageContext.request.contextPath}/style/formes.css" rel="stylesheet">
<title>Fórum Axios</title>
<style>

.footer  a {
  display: block;
  margin-bottom: 10px;
  margin-top: 20px;
  padding: 10px;
  background-color: #f8f9fa;
  border-radius: 4px;
  text-decoration: none;
  color: #333;
  transition: background-color 0.3s;
}

.footer a:hover {
  background-color: #007bff;
  color: white;
  text-decoration: none;
}

</style>
</head>
<body>
	<header>
		<div class="header_content">
			<div class="logo">
				<img alt="logo"
					src="${pageContext.request.contextPath}/assets/wordblue.ico"
					class="logotipo">

				<form action="" method="get">
					<input type="text" name="postagem"
						placeholder="Procurar usuário...">
				</form>
			</div>
			<div class="nav_bar">
				<ul>
					<li><a href="https://axios-xi-woad.vercel.app/"> Home </a></li>

					<li><a href="https://axios-xi-woad.vercel.app/Loja"> Loja
					</a></li>

					<li><a href="https://axios-xi-woad.vercel.app/Vagas">
							Vagas de emprego </a></li>
				</ul>
			</div>
		</div>
	</header>

	<div class="container">
		<div class="header">
			<img src="${pageContext.request.contextPath}/assets/user.ico"
				alt="foto do usuário" width="50" height="50">
			<form class="forme-postar">
				
				<input type="text" name="postagem" placeholder="Digite sua mensagem..."> 
				
				<button class="enviar" name="postar" onclick="enviarPostagem()"><img src="${pageContext.request.contextPath}/assets/enviar.ico"
				alt="foto do usuário" width="35" height="35">
				</button>
			
			</form>
		</div>

		<div class="menu">
			
			<div class="user-info">
				<img src="${pageContext.request.contextPath}/assets/user.ico"
					alt="foto do usuário" width="50" height="50" id="user-photo">
				<h4 id="welcome-text">Bem-vindo!</h4>
				<p id="username-text">Usuário visitante</p>



				<div class="area_login_cadastro">
					<button type="button" id="botao_cadastro" class="btn btn-primary"
						data-bs-toggle="modal" data-bs-target="#registerModal">
						Cadastrar</button>
					<button type="button" class="btn btn-primary"
						data-bs-toggle="modal" data-bs-target="#loginModal" id="login-btn">
						Entrar</button>
				</div>

				<button type="button" class="btn btn-danger user-logged-in"
					id="logout-btn" onclick="sair()" style="display: none;">
					Sair</button>
			</div>
			
			<br>

			
			<h3>Links Úteis</h3>
			<a href="#">Repositório GitHub</a> <a
				href="https://docs.oracle.com/en/java/">Documentação Java</a> <a
				href="#">Comunidade</a>
		</div>


		<div class="content">
			<div id="postagens-container">
				<div class="text-center mt-3">
					<div class="spinner-border" role="status" id="loading-spinner">
						<span class="visually-hidden">Carregando...</span>
					</div>
				</div>
			</div>
		</div>

		<div class="footer">
			<img src="${pageContext.request.contextPath}/assets/banner.png" alt="banner de boas vinda, entre na nossa comunidade do whatsapp" width="100%" height="60%">
			<a href="#">Comunidade</a>
		</div>
	</div>

	<!-- Modal de Cadastro -->
	<div class="modal fade" id="registerModal" tabindex="-1"
		aria-labelledby="registerModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h1 class="modal-title fs-5" id="registerModalLabel">Cadastrar
						Nova Conta</h1>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
					<div class="modal-form">
						<form name="formeCadastro" class="formeCadastro">
							<label for="login-username" class="form-label">Nome de Usuário:</label>
							<input name="nomeUsuario" placeholder="Nome de Usuário" type="text" id="nomeUsuario" required>
							<br>
							<label for="login-username" class="form-label">Email:</label> 
							<input name="email" placeholder="Email" type="email" id="email" required>
							<br>
							<label for="login-username" class="form-label">Senha:</label>
							<input name="senha" placeholder="Senha" type="password" id="senha" required>
							<br>
							<label for="login-username" class="form-label">Confirmar Senha:</label> 
							<input name="confirmarSenha" placeholder="Confirmar Senha" type="password" id="senhaC" required>

						<div class="footer-modal">
						
							<button type="button" class="btn btn-secondary"
								data-bs-dismiss="modal">Fechar</button>
								
							<button type="button" class="btn btn-primary"
								onclick="cadastrar()">Cadastrar-se</button>

							<div id="spinner" class="spinner-border text-primary ms-2"
								role="status" style="display: none;">
								<span class="visually-hidden">Carregando...</span>
							</div>
						</div>
					</form>
					</div>
				</div>
			</div>
		</div>
	

	<!-- Modal de Login -->
	<div class="modal fade" id="loginModal" tabindex="-1"
		aria-labelledby="loginModalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header">
					<h1 class="modal-title fs-5" id="loginModalLabel">Entrar na
						Conta</h1>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<form id="login-form" name="login-form">
						<div class="mb-3">
							<label for="login-username" class="form-label">Usuário ou
								Email:</label> 
								<input type="text" class="form-control" id="login-username" name="usernameE" required>
						</div>
						<div class="mb-3">
							<label for="login-password" class="form-label">Senha:</label> 
							<input type="password" class="form-control" id="login-password" name="senhaE" required>
						</div>

						<button type="submit" class="btn btn-primary" id="login-submit" onclick="entar()" >Entrar</button>
					</form>
				</div>
			</div>
		</div>
	</div>
	
	<script src="${pageContext.request.contextPath}/javascript/javascript.js"></script>
	<script src="${pageContext.request.contextPath}/javascript/entrar.js"></script>
	<script src="${pageContext.request.contextPath}/javascript/sair.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
	
	
</body>
</html>