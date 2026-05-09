public class ZooExceptions {
    // Custom exception for when a person is not found in the zoo system
    public static class PersonNotFoundException extends Exception {
        public PersonNotFoundException(String message) {
            super(message);
        }
    }
    // Custom exception for when an animal is not found in the zoo system
    public static class AnimalNotFoundException extends Exception {
        public AnimalNotFoundException(String message) {
            super(message);
        }
    }
    // Custom exception for when there is not enough food available to feed an animal
    public static class NotEnoughFoodException extends Exception {
        public NotEnoughFoodException(String message) {
            super(message);
        }
    }
    // Custom exception for when the input provided for the number of meals is invalid
    public static class InvalidMealInputException extends Exception {
        public InvalidMealInputException(String message) {
            super(message);
        }
    }
    // Custom exception for when a visitor attempts to feed an animal, which is unauthorized
    public static class UnauthorizedFeedingException extends Exception {
        public UnauthorizedFeedingException(String message) {
            super(message);
        }
    }
}

