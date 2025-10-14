package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Mutter;
import util.DBManager;

/**
 * データの取得＆セット
 */
public class MuttersDAO {

	/**
	 * データの取得
	 */
	public List<Mutter> findAll() {

		List<Mutter> list = new ArrayList<Mutter>();

		// データベースへの接続
		try (Connection conn = DBManager.getConnection()) {

			// SELECT文を準備(IDの大きい順)
			String sql = "SELECT ID, NAME, TEXT FROM MUTTERS ORDER BY ID DESC";
			PreparedStatement pStmt = conn.prepareStatement(sql);

			// SELECT文を実行し、結果表を取得
			ResultSet rs = pStmt.executeQuery();

			// レコード内容を取り出す
			while (rs.next()) {
				int id = rs.getInt("ID");
				String name = rs.getString("NAME");
				String text = rs.getString("TEXT");
				Mutter mutter = new Mutter(id, name, text);
				list.add(mutter);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return list;
	}

	/**
	 * つぶやきをデータベースに送る
	 */
	public boolean create(Connection conn, Mutter mutter) throws SQLException {

		String sql = "INSERT INTO MUTTERS(NAME, TEXT) VALUES(?, ?)";
		PreparedStatement pStmt = conn.prepareStatement(sql);
		pStmt.setString(1, mutter.getUsername());
		pStmt.setString(2, mutter.getText());

		int result = pStmt.executeUpdate();
		return result == 1;
	}

}
