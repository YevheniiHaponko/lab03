import java.util.Arrays;

public class UserStory extends Ticket {
    private final UserStory[] dependencies;

    public UserStory(int id, String name, int estimate, UserStory... dependencies) {
        super(id, name, estimate);
        if (dependencies != null) {
            this.dependencies = Arrays.copyOf(dependencies, dependencies.length);
        } else {
            this.dependencies = new UserStory[0];
        }
    }

    @Override
    public void complete() {
        for (UserStory dependency : dependencies) {
            if (dependency != null && !dependency.isCompleted()) {
                return;
            }
        }
        super.complete();
    }

    public UserStory[] getDependencies() {
        return Arrays.copyOf(dependencies, dependencies.length);
    }

    @Override
    public String toString() {
        return "[US " + getId() + "] " + getName();
    }
}