#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class encapsulates the scoring logic, tracking the player's
 * score and the number of tanks destroyed. It provides methods to update
 * the score based on game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and sets the initial tank count.
     */
    Score();

    /**
     * @brief Updates the score based on game events.
     * 
     * This method is called when a tank is destroyed to increment the score
     * and update the tank count. It can be extended to handle other scoring
     * events in the future.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score as an integer.
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The number of tanks destroyed as an integer.
     */
    int get_tanks_destroyed() const;

private:
    int score_;          // Current game score
    int tanks_destroyed_; // Number of tanks destroyed
};

#endif // SCORE_H