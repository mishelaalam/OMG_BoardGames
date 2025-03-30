package utilities;

import java.util.Timer;
import java.util.TimerTask;

/**
 * The GameTimer class provides a countdown timer that runs for a specified number of seconds.
 * it will execute a specified timeout action.
 */
public class GameTimer {


    private Timer timer;

    private TimerTask timerTask;

    // The remaining seconds in the countdown.
    private int secondsRemaining;

    // A flag indicating whether the timer has run out of time.
    private boolean timeUp;

    /**
     * Constructs a GameTimer with an initial number of seconds and a timeUp flag.
     * @param secondsRemaining the total seconds for the countdown
     * @param timeUp           the initial state of the timeUp flag
     */
    public GameTimer(int secondsRemaining, boolean timeUp) {
        this.secondsRemaining = secondsRemaining;
        this.timeUp = timeUp;
    }

    /**
     * Starts the countdown timer.
     * It schedules a TimerTask that decreases the remaining seconds every second.
     * When the time reaches zero or below, it stops the timer and executes the timeout action.
     * @param timeoutAction a Runnable representing the action to be executed when time runs out.
     */
    public void start(Runnable timeoutAction) {
        // Stop any previous timer to avoid multiple timers running concurrently.
        stop();

        this.timeUp = false;
        timer = new Timer();

        // Define the TimerTask that decrements the remaining seconds every second.
        timerTask = new TimerTask() {
            @Override
            public void run() {
                secondsRemaining--;
                if (secondsRemaining <= 0) {
                    timeUp = true;
                    stop();
                    // Execute the provided timeout action.
                    timeoutAction.run();
                }
            }
        };

        // Schedule the TimerTask to run every 1000 milliseconds (1 second),
        timer.scheduleAtFixedRate(timerTask, 0, 1000);
    }

    /**
     * Stops the countdown timer and cancels the running TimerTask.
     */
    public void stop() {

        if (timer != null) {
            timer.cancel();
            timer = null;
        }

        if (timerTask != null) {
            timerTask.cancel();
            timerTask = null;
        }
    }

    /**
     * Returns the number of seconds remaining in the countdown.
     * @return the number of seconds left
     */
    public int getSecondsRemaining() {
        return secondsRemaining;
    }

    /**
     * Returns whether the timer has expired
     * @return true if the countdown has reached zero; false otherwise.
     */
    public boolean isTimeUp() {
        return timeUp;
    }
}
