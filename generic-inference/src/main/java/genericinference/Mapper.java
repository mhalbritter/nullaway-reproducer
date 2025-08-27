package genericinference;

import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

/**
 * @author Moritz Halbritter
 */
class Mapper {
    public static Mapper get() {
        return new Mapper();
    }

    public <T extends @Nullable Object> Source<T> from(T value) {
        return from(() -> value);
    }

    public <T extends @Nullable Object> Source<T> from(Supplier<T> supplier) {
        return new Source<>();
    }

    public static class Source<T extends @Nullable Object> {

    }
}
