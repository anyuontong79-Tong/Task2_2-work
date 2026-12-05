package hospital.common;

public abstract class Staff {

    private final String name;          // private: only the Staff class itself
    protected final String staffId;     // protected: Staff and its subclasses (even in other packages)

    protected Staff(String name, String staffId) {
        this.name = name;
        this.staffId = staffId;
    }

    public String getName() {           // public: visible everywhere
        return name;
    }

    public abstract String getRole();

    protected void logAction(String action) {   // protected: for subclasses only
        System.out.println("[LOG] " + getRole() + " " + name + " (" + staffId + "): " + action);
    }
}
