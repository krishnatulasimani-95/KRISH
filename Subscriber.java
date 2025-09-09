package helllo;


public class Subscriber {
    private int id;
    private String name;
    private String email;
    private Plan currentplan;
    private String status;  // e.g., TRIAL, ACTIVE, INACTIVE

    public Subscriber(int id, String name, String email, Plan currentPlan) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.currentplan = currentPlan;
        this.status = "TRIAL";
    }

    public void subscribe(Plan plan) {
        this.currentplan = plan;
        this.status = "ACTIVE";
    }

    public void changePlan(Plan newPlan) {
        this.currentplan = newPlan;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Plan getCurrentplan() { return currentplan; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displaySubscriberInfo() {
        System.out.println("Subscriber ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Plan: " + currentplan.getName());
        System.out.println("Status: " + status);
    }
}

