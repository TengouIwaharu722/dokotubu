package bo;


import java.sql.Connection;
import java.sql.SQLException;

import dao.MuttersDAO;
import model.Mutter;
import util.DBManager;

/**
 * つぶやきをデータベースに入れる
 * ※トランザクション
 */
public class PostMutterLogic {
	public boolean execute(Mutter mutter) {
		try (Connection conn = DBManager.getConnection()) {
			conn.setAutoCommit(false); // トランザクション開始

			MuttersDAO dao = new MuttersDAO();
			boolean result = dao.create(conn, mutter);

			if (result) {
				conn.commit(); // 成功時コミット
			} else {
				conn.rollback(); // 失敗時ロールバック
			}
			return result;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}