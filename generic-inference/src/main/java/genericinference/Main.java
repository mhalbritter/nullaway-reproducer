package genericinference;

import org.jspecify.annotations.Nullable;

/**
 * @author Moritz Halbritter
 */
class Main {
    private final @Nullable Boolean nullableBoolean = null;
    private final Boolean bool = true;

    private void run() {
        // This doesn't work, but it should
        Mapper.get().from(this.nullableBoolean);
        // This works
        Mapper.get().from(() -> this.nullableBoolean);

        // This works
        Mapper.get().from(this.bool);
        // This works
        Mapper.get().from(() -> this.bool);
    }

    public static void main(String[] args) {
        new Main().run();
    }
}
