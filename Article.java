class Article{

	int articleId;
	String title;
	String author;

	public Article(int articleId,String title,String author){
		this.articleId=articleId;
		this.title=title;
		this.author=author;
	}

	public void getArticleDetails(){
		System.out.println("Article Id : "+articleId);
		System.out.println("Title : "+title);
		System.out.println("Author : "+author);
	}
}