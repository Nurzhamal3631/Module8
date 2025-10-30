package practice8.decorator;

public abstract class ReportDecorator implements IReport {
    protected IReport wrappee;

    public ReportDecorator(IReport wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public String generate() {
        return wrappee.generate();
    }
}
