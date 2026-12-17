package authentication;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Benchmark)
@Warmup(iterations = 2, time = 1)
@Measurement(iterations = 3, time = 1)
@Fork(1)
public class SleightBenchmark {
    @Param({"ELF-AB12-CD34-EF56Z", "ELF-AB12-CD34-EF56X", "INVALID"})
    String code;

    @Benchmark
    public boolean oldIsValidCode() {
        return Sleigh.isValidCode(code);
    }

    @Benchmark
    public boolean newIsValid() {
        return Sleigh.isValid(code);
    }

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(SleightBenchmark.class.getSimpleName())
                .build();
        new Runner(opt).run();
    }
}
