package model;


import dao.MuttersDAO;

/**
 * つぶやきをデータベースに入れる
 */
public class PostMutterLogic {
	public void execute(Mutter mutter) {
		MuttersDAO dao = new MuttersDAO();
		dao.create(mutter);
		
	}

}
