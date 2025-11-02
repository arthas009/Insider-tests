package interfaces;

/**
 * Interface IConfigurationReader
 * Defines contract for reading configuration from files
 */
public interface IConfigurationReader {

    /**
     * Gets variable value from configuration
     *
     * @param varName Variable name to retrieve
     * @return Variable value as string
     */
    String getVariable(String varName);
}

