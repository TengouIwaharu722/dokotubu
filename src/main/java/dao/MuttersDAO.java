package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Mutter;

public class MuttersDAO {
	//final static String JDBC_URL = "jdbc:h2:file:C:/Desktop/H2DB/dokotubu";
	final static String JDBC_URL = "jdbc:h2:file:C:/Users/uedak/Desktop/H2/data/dokotubu";
	final static String DB_USER = "sa";
	final static String DB_PASS = "";

	/**
	 * データの取得
	 */
	public List<Mutter> findAll() {

		List<Mutter> list = new ArrayList<Mutter>();

		// JDBCドライバーを読み込む
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		 //データベースへの接続
		 try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {
			 
			 // SELECT文を準備(IDの大きい順)
			 String sql = "SELECT ID, NAME, TEXT FROM MUTTERS ORDER BY ID DESC";
			 PreparedStatement pStmt = conn.prepareStatement(sql);
		 
			 // SELECT文を実行し、結果表を取得
			 ResultSet rs = pStmt.executeQuery();

			//レコード内容を取り出す
			 while (rs.next()) {
				 int id = rs.getInt("ID");
				 String name = rs.getString("NAME");
				 String text = rs.getString("TEXT");
				 Mutter mutter = new Mutter(id, name, text);
				 list.add(mutter);
			 }
			 
		 }catch(SQLException e) {
			 e.printStackTrace();
			 return null;
		 }
		return list;
	}

	/**
	 * 	つぶやきをデータベースに送る
	 */
	public boolean create(Mutter mutter) {
		
		// JDBCドライバーを読み込む
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}
		
		 //データベースへの接続
		 try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {

			 // INSERT文の準備(idは自動連番なので指定しなくてよい）
	      String sql = "INSERT INTO MUTTERS(NAME, TEXT) VALUES(?, ?)";
	      PreparedStatement pStmt = conn.prepareStatement(sql);
	      
	      // INSERT文中の「?」に使用する値を設定しSQLを完成
	      pStmt.setString(1, mutter.getUsername());
	      pStmt.setString(2, mutter.getText());

	      // INSERT文を実行（resultには追加された行数が代入される）
	      int result = pStmt.executeUpdate();
	      if (result != 1) {
	        return false;
	      }
			 
		 }catch(SQLException e) {
			 e.printStackTrace();
			 return false;
		 }
		
		
		return true;
	}
}
