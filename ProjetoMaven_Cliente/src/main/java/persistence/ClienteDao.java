package persistence;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Cliente;

public class ClienteDao implements ICrud<Cliente> {
	
	private GenericDao gDao;
	
	public ClienteDao(GenericDao gDao) {
		this.gDao = gDao;
	}

	@Override
	public Cliente buscar(Cliente cliente) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "SELECT cpf, nome, email, limiteCredito, dtNascimento FROM Cliente WHERE cpf = ?";
		PreparedStatement ps = c.prepareStatement(sql);
		ps.setString(1, cliente.getCpf());
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			cliente.setCpf(rs.getString("cpf"));
			cliente.setNome(rs.getString("nome"));
			cliente.setEmail(rs.getString("email"));
			cliente.setLimiteCredito(rs.getDouble("limiteCredito"));
			cliente.setDtNascimento(LocalDate.parse(rs.getString("dtNascimento")));
		}
		rs.close();
		ps.close();
		return cliente;
	}

	@Override
	public List<Cliente> listar() throws SQLException, ClassNotFoundException {
		List<Cliente> clientes = new ArrayList<>();
		Connection c = gDao.getConnection();
		String sql = "SELECT cpf, nome, email, limiteCredito, CONVERT(CHAR(10), dtNascimento, 103) AS dtNasc " +
		"FROM cliente";
		PreparedStatement ps =  c.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Cliente cliente = new Cliente();
			cliente.setCpf(rs.getString("cpf"));
			cliente.setNome(rs.getString("nome"));
			cliente.setEmail(rs.getString("email"));
			cliente.setLimiteCredito(rs.getDouble("limiteCredito"));
			cliente.setDtNascimento(LocalDate.parse(rs.getString("dtNascimento")));
			
			clientes.add(cliente);
		}
		ps.close();
		rs.close();
		return clientes;
	}
	
//	@Override
//	public void inserir(Pessoa pessoa) throws SQLException, ClassNotFoundException {
//		Connection c = gDao.getConnection();
//		String sql = "INSERT INTO pessoa VALUES (?,?,?,?)";
//		PreparedStatement ps = c.prepareStatement(sql);
//		ps.setInt(1,pessoa.getId());
//		ps.setString(2,pessoa.getNome());
//		ps.setString(3, pessoa.getNascimento().toString());
//		ps.setString(4,pessoa.getEmail());
//		ps.execute();
//		ps.close();
//	}
//
//	@Override
//	public void atualizar(Pessoa pessoa) throws SQLException, ClassNotFoundException {
//		Connection c = gDao.getConnection();
//		String sql = "UPDATE pessoa SET nome = ?, nascimento = ?, email =? WHERE id = ?";
//		PreparedStatement ps = c.prepareStatement(sql);
//		ps.setString(1,pessoa.getNome());
//		ps.setString(2, pessoa.getNascimento().toString());
//		ps.setString(3,pessoa.getEmail());
//		ps.setInt(4,pessoa.getId());
//		ps.execute();
//		ps.close();
//	}
//
//	@Override
//	public void excluir(Pessoa pessoa) throws SQLException, ClassNotFoundException {
//		Connection c = gDao.getConnection();
//		String sql = "DELETE pessoa WHERE id = ?";
//		PreparedStatement ps = c.prepareStatement(sql);
//		ps.setInt(1,pessoa.getId());
//		ps.execute();
//		ps.close();
//	}
	
	@Override
	public String inserir(Cliente cl) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{Call sp_cliente(?,?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "I");
		cs.setString(2, cl.getCpf());
		cs.setString(3, cl.getNome());
		cs.setString(4, cl.getEmail());
		cs.setDouble(5, cl.getLimiteCredito());
		cs.setString(6, cl.getDtNascimento().toString());
		cs.registerOutParameter(7, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(7);
		
		cs.close();
		c.close();
		return saida;
		
	}

	@Override
	public String atualizar(Cliente cl) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{Call sp_cliente(?,?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "U");
		cs.setString(2, cl.getCpf());
		cs.setString(3, cl.getNome());
		cs.setString(4, cl.getEmail());
		cs.setDouble(5, cl.getLimiteCredito());
		cs.setString(6, cl.getDtNascimento().toString());
		cs.registerOutParameter(7, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(7);
		
		cs.close();
		c.close();
		return saida;
		
	}

	@Override
	public String excluir(Cliente cl) throws SQLException, ClassNotFoundException {
		Connection c = gDao.getConnection();
		String sql = "{Call sp_cliente(?,?,?,?,?,?,?)}";
		CallableStatement cs = c.prepareCall(sql);
		cs.setString(1, "D");
		cs.setString(2, cl.getCpf());
		cs.setNull(3, Types.VARCHAR);
		cs.setNull(4, Types.VARCHAR);
		cs.setNull(5, Types.VARCHAR);
		cs.setNull(6, Types.VARCHAR);
		cs.registerOutParameter(7, Types.VARCHAR);
		
		cs.execute();
		String saida = cs.getString(7);
		
		cs.close();
		c.close();
		return saida;
	}
}