package casoDeUsoPatronDecorator;

public class BookReward extends RewardDecorator {

    private final Book book;

    public BookReward(RewardComponent rewardComponent, Book book) {
        super(rewardComponent);
        this.book = book;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " con libro " + this.book.toString() + ")";
    }
}