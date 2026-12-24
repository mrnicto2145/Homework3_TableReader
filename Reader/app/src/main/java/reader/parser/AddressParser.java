package reader.parser;

import java.nio.file.Path;

import reader.exception.AddressParseException;

/**
 * Common contract for reading address records from a directory file.
 *
 * <p>Implementations read the file sequentially and pass each record to the
 * given handler as soon as it is read, without keeping the whole file in
 * memory. This lets the rest of the application work the same way regardless
 * of the file format.
 */
public interface AddressParser {

    /**
     * Reads all records from the file and passes each one to {@code handler}.
     *
     * <p>Records that cannot be interpreted (missing fields, non-numeric floor)
     * are skipped and reported with {@link AddressHandler#onInvalidRecord()}.
     * Errors that make further reading impossible are reported with an exception.
     *
     * @param file    path to the directory file
     * @param handler receiver of the parsed and skipped records
     * @throws AddressParseException if the file cannot be read or its
     *                               structure is broken
     */
    void parse(Path file, AddressHandler handler) throws AddressParseException;
}
