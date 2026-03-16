class NewsPaper{

	String paperName;
	int paperId;

	Article article;

	public void getNewsPaperDetails(){
		this.article.getArticleDetails();
		System.out.println("Paper Name : " + paperName);
		System.out.println("Paper Id : " + paperId);
	}
}