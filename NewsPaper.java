class NewsPaper{

	String paperName;
	int paperId;
	String[] categories;

	Article article;

	public NewsPaper(String paperName,int paperId,String[] categories,Article article){
		this.paperName=paperName;
		this.paperId=paperId;
		this.categories=categories;
		this.article=article;
	}

	public void getNewsPaperDetails(){
		this.article.getArticleDetails();
		System.out.println("Paper Name : "+paperName);
		System.out.println("Paper Id : "+paperId);
		System.out.println("Categories : "+categories);
	}
}