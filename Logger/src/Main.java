public class Main {
    static void main() {
        SimpleLogger logger = new SimpleLogger();
        logger.log("message");

        SmartLogger smartLogger = new SmartLogger();
        smartLogger.log("message");
        smartLogger.log("message erRor");
        smartLogger.log("CountertERRORism");
        smartLogger.log("message erRor.");
        smartLogger.log("message \"erRor\"");

    }
}
