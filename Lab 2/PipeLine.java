import java.util.ArrayList;
import java.util.List;

public class PipeLine<T, R> {
    private final List<Transformer<?, ?>> transformers = new ArrayList<>();

    public PipeLine() {
    }

    public <S> PipeLine<T, S> addTransformer(Transformer<R, S> transformer) {
        PipeLine<T, S> newPipeline = new PipeLine<>();
        newPipeline.transformers.addAll(this.transformers);
        newPipeline.transformers.add(transformer);
        return newPipeline;
    }

    public R execute(T input) {
        Object current = input;

        for (Transformer<?, ?> transformer : transformers) {
            @SuppressWarnings("unchecked")
            Transformer<Object, Object> castedTransformer = (Transformer<Object, Object>) transformer;
            current = castedTransformer.transform(current);
        }

        @SuppressWarnings("unchecked")
        R result = (R) current;
        return result;
    }
}

class Pipeline<T> extends PipeLine<T, T> {
}
