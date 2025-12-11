package forum_axios.controle;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import forum_axios.controle.seguranca.criptografia;
import forum_axios.dao.util.conexao;
import java.io.IOException;
import java.sql.Connection;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class indexControle
 */
@WebServlet("/indexControle")
public class indexControle extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public indexControle() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processarRequisicao(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processarRequisicao(request, response);
	}

	private void processarRequisicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String acao = request.getParameter("acao");

		try {
			if (acao == null || acao.trim().isEmpty()) {
				response.sendRedirect(request.getContextPath() + "/index.jsp");
				return;
			}

			switch (acao) {
			case "logof":
				sair(request, response);
				break;

			case "inserir":
				cadastrar(request, response);
				break;

			case "acessar":
				entarUser(request, response);
				break;

			case "enviarP":
				enviarPostagem(request, response);
				break;

			case "mostrarP":
				mostrarPostagens(request, response);
				break;

			case "comentarP":
				enviarcomentariodapostagem(request, response);
				break;

			case "cadastrarF":
				enviarFotoparaoBanco(request, response);
				break;

			default:
				response.sendRedirect(request.getContextPath() + "/index.jsp");
				break;
			}

		} catch (Exception ex) {
			throw new ServletException(ex);
		}
	}

	private void cadastrar(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String nomeUsuario = request.getParameter("nomeUsuario");
	    String email = request.getParameter("email");
	    String senha = request.getParameter("senha");
	    String senhaC = request.getParameter("confirmarSenha");


	    if (nomeUsuario == null || nomeUsuario.trim().isEmpty() ||
	        email == null || email.trim().isEmpty() ||
	        senha == null || senha.trim().isEmpty()) {
	        
	    	response.setContentType("text/plain");
            response.getWriter().write("os dados estão vazios! Preencha todo os campos");
            System.out.println("os dados estão vazios");
	        return;
	    }
	    
	    if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
	    	response.setContentType("text/plain");
            response.getWriter().write("tá faltando o @");
            System.out.println("tá faltando o @");
	        return;
	    }

	   
	    if (email.length() > 50 || nomeUsuario.length() > 50) {
	    	response.setContentType("text/plain");
            response.getWriter().write("Nome ou e-mail muito longos");
            System.out.println("Nome ou email muito longo");
	        return;
	    }

	    if (!senha.equals(senhaC)) {
	    	response.setContentType("text/plain");
            response.getWriter().write("As senhas não conferem");
            System.out.println("senhas não sao iguais");
	        return;
	    }

	    if (senha.length() < 8) {
	        response.setContentType("text/plain");
	        response.getWriter().write("A senha deve ter pelo menos 8 caracteres");
	        System.out.println("senha deve ter pelo menos 8 caracteres");
	        return;
	    }

	    boolean fraca = senha.length() < 8 
	        || !senha.matches(".*[A-Z].*") 
	        || !senha.matches(".*[0-9].*") 
	        || !senha.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

	    if (fraca) {
	        response.setContentType("text/plain");
	        response.getWriter().write("a senha é muito fraca para ser salva, Para a sua segurança, ponha caracteres especiais e número");
	        System.out.println("A senha é muito fraca para ser salva, tente por caracteres especiais e números");
	        return;
	    }


	    if (!senha.equals(senhaC)) {
	    	response.setContentType("text/plain");
            response.getWriter().write("senhas não conferem, verifique novamente as senhas");
	    	System.out.println("senhas não conferem");
	        return;
	    }else {
	    	
	    	char[] suspeitos = { '<', '>', '\'', '"', ';', '-', '=', '{', '}', '(', ')', '?' };
	    	
		    for (char c : senha.toCharArray()) {
		        for (char s : suspeitos) {
		            if (c == s) {
		            	response.setContentType("text/plain");
		                response.getWriter().write("jura mesmo que vai conseguir ? faz o cadastro corretamente Man, tenta fazer moda não");
		            	System.out.println("se chegou até aqui, você quer muito sentar no pudim garai");
		                return;
		            }
		        }
		    }
		    
		    for (char c : nomeUsuario.toCharArray()) {
		        for (char s : suspeitos) {
		            if (c == s) {
		            	response.setContentType("text/plain");
		                response.getWriter().write("jura mesmo que vai conseguir ? faz o cadastro corretamente Man, tenta fazer moda não");
		            	System.out.println("se chegou até aqui, você quer muito sentar no pudim garai");
		                return;
		            }
		        }
		    }
		    
		    for (char c : email.toCharArray()) {
		        for (char s : suspeitos) {
		            if (c == s) {
		            	response.setContentType("text/plain");
		                response.getWriter().write("jura mesmo que vai conseguir ? faz o cadastro corretamente Man, tenta fazer moda não");
		            	System.out.println("se chegou até aqui, você quer muito sentar no pudim garai");
		                return;
		            }
		        }
		    }
		    
		    String hash = criptografia.gerarHash(senha);
		    
	    	try (Connection conexaoJDBC = conexao.getConexao()) {
		        if (conexaoJDBC == null) {
		        	response.setContentType("text/plain");
	                response.getWriter().write("Falha ao se conectar com o banco de dados");
		        	System.out.println("deu ruim ao conectar no banco de dados, da uma olhada se tem algum conexao disponivel");
		            return;
		        }

		        String sql = "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)";
		        try (PreparedStatement stmt = conexaoJDBC.prepareStatement(sql)) {
		            stmt.setString(1, nomeUsuario);
		            stmt.setString(2, email);
		            stmt.setString(3, hash);

		            int linhasAfetadas = stmt.executeUpdate();

		            if (linhasAfetadas > 0) {
		                response.setContentType("text/plain");
		                response.getWriter().write("Cadastro realizado com sucesso! Seja bem vindo ao Nosso fórum");
		            } else {
		                response.setContentType("text/plain");
		                response.getWriter().write("Falha ao cadastrar usuário.");
		            }
		        }
		    } catch (SQLException e) {
		    	 response.setContentType("text/plain");
		    	 response.getWriter().write("o usuario ou email já existe, Crie outro usuario ou email");
		    	 System.out.println("os dados estão vazios" + e.getMessage());
		    }
		}
	    }

	private void entarUser(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    
	}
	

	private void enviarPostagem(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}
	
	

	private void mostrarPostagens(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("funcionando");

	}

	private void sair(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("funcionando");

	}


	private void enviarcomentariodapostagem(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("funcionando");
	}

	private void enviarFotoparaoBanco(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("funcionando");
	}

}
