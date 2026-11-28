// Собственный тип исключения отделяет ошибку ключа от остальных ошибок.
final class InvalidKeyException extends Exception {
    InvalidKeyException(String message) {
        super(message);
    }
}
