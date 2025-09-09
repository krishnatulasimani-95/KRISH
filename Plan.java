package helllo;

import java.util.List;

public class Plan {
    protected int planId;
    protected String name;
    protected double monthlyPrice;
    protected List<String> features;
    protected int trialDays;

    public Plan(int planId, String name, double monthlyPrice, List<String> features, int trialDays) {
        this.planId = planId;
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.features = features;
        this.trialDays = trialDays;
    }

    public double computeAmount() {
        return monthlyPrice;
    }

    public int getPlanId() { return planId; }
    public String getName() { return name; }
    public double getMonthlyPrice() { return monthlyPrice; }
    public int getTrialDays() { return trialDays; }

    public void displayFeatures() {
        System.out.println("Features:");
        for (String feature : features) {
            System.out.println("- " + feature);
        }
    }
}

