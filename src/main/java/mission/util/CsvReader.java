package mission.util;

import java.io.File;
import java.io.IOException;

public abstract class CsvReader<T> {
    public abstract T read() throws IOException;
}
