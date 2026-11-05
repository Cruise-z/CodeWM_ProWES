#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the game score and scoring logic.
 * 
 * This class encapsulates the behavior and state of the score,
 * including tracking points earned by the player.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score based on game events.
     * 
     * This method should be called when the player earns points,
     * such as when passing through pipes.
     */
    void update();

    /**
     * @brief Get the current score.
     * 
     * @return int The player's current score.
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero.
     * 
     * This method clears the current score and resets it to the starting value.
     */
    void reset();

private:
    int score; ///< Current score value
};

#endif // SCORE_H