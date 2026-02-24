package br.com.wmw.integradorfront.http;
import br.com.wmw.integradorfront.http.dto.ClienteDto;
import totalcross.io.ByteArrayStream;
import totalcross.io.IOException;
import totalcross.json.JSONObject;
import totalcross.net.HttpStream;
import totalcross.net.URI;

public class ClienteHttpClient {

	private static final String BASE_URL = "http://localhost:8080/clientes";

	public HttpResposta post(ClienteDto dto) {
		try {
			JSONObject json = new JSONObject();
			json.put("nome", dto.getNome());
			json.put("tipoPessoa", dto.getTipoPessoa());
			json.put("cpfCnpj", dto.getCpfCnpj());
			json.put("telefone", dto.getTelefone());
			json.put("email", dto.getEmail());
			String corpo = json.toString();

			HttpStream.Options options = new HttpStream.Options();
			options.httpType = HttpStream.POST;
			options.setContentType("application/json");
			options.setCharsetEncoding("UTF-8");
			options.postData = corpo;

			HttpStream httpStream = new HttpStream(new URI(BASE_URL), options);

			try (ByteArrayStream bas = new ByteArrayStream(4096)) {
				bas.readFully(httpStream, 10, 2048);
				String resposta = new String(bas.getBuffer(), 0, bas.available());

				return new HttpResposta(httpStream.responseCode, resposta);
			}

		} catch (IOException e) {
			return new HttpResposta(0, "Sem conexão: " + e.getMessage());
		}
	}

	public HttpResposta put(ClienteDto dto) {
		try {
			JSONObject json = new JSONObject();
			json.put("telefone", dto.getTelefone());
			json.put("email", dto.getEmail());
			String corpo = json.toString();

			HttpStream.Options options = new HttpStream.Options();
			options.httpType = HttpStream.PUT;
			options.setContentType("application/json");
			options.setCharsetEncoding("UTF-8");
			options.postData = corpo;

			HttpStream httpStream = new HttpStream(new URI(BASE_URL + "/" + dto.getId()), options);

			try (ByteArrayStream bas = new ByteArrayStream(4096)) {
				bas.readFully(httpStream, 10, 2048);
				String resposta = new String(bas.getBuffer(), 0, bas.available());

				return new HttpResposta(httpStream.responseCode, resposta);
			}

		} catch (IOException e) {
			return new HttpResposta(0, "Sem conexão: " + e.getMessage());
		}
	}

	public HttpResposta delete(Long id) {
		try {
			HttpStream.Options options = new HttpStream.Options();
			options.httpType = HttpStream.DELETE;

			HttpStream httpStream = new HttpStream(new URI(BASE_URL + "/" + id), options);

			try (ByteArrayStream bas = new ByteArrayStream(4096)) {
				bas.readFully(httpStream, 10, 2048);
				String resposta = new String(bas.getBuffer(), 0, bas.available());

				return new HttpResposta(httpStream.responseCode, resposta);
			}

		} catch (IOException e) {
			return new HttpResposta(0, "Sem conexão: " + e.getMessage());
		}
	}

	public HttpResposta get() {
		try {
			HttpStream.Options options = new HttpStream.Options();
			options.httpType = HttpStream.GET;

			HttpStream httpStream = new HttpStream(new URI(BASE_URL), options);

			try (ByteArrayStream bas = new ByteArrayStream(8192)) {
				bas.readFully(httpStream, 10, 2048);
				String resposta = new String(bas.getBuffer(), 0, bas.available());

				return new HttpResposta(httpStream.responseCode, resposta);
			}

		} catch (IOException e) {
			return new HttpResposta(0, "Sem conexão: " + e.getMessage());
		}
	}

}
