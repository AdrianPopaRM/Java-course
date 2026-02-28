package teme.w09_exceptions_files.ex2_reactor;

class ReactorCriticalException extends Exception {
    ReactorCriticalException() {
        System.out.println("The power output is above the critical power!");
    }
}
