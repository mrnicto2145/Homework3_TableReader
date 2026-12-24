package reader.parser;

import reader.model.Address;

/**
 * Receiver of the results of parsing a directory file.
 *
 * <p>A parser calls {@link #onAddress(Address)} for every record it could
 * interpret and {@link #onInvalidRecord()} for every record it had to skip,
 * so that skipped data does not go unnoticed.
 */
public interface AddressHandler {

    /**
     * Handles a successfully parsed record.
     *
     * @param address parsed record
     */
    void onAddress(Address address);

    /**
     * Notes a record that was skipped because it could not be interpreted
     * (missing or empty field, non-numeric floor).
     */
    void onInvalidRecord();
}
