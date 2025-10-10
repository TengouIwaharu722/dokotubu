package model;

import java.util.List;

import dao.MuttersDAO;

/**
 * データベースから全データ取得
 */
public class GetMutterListLogic{
	
	public List<Mutter> execute(){
		MuttersDAO dao = new MuttersDAO();
		return dao.findAll();
	}
}

