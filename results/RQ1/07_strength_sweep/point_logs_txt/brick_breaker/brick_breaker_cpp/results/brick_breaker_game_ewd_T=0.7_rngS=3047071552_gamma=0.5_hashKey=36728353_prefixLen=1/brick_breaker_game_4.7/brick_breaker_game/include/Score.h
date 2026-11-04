#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * The Score class handles score tracking, updating, and retrieval
 * during gameplay.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score
     * 
     * Increases the score by the specified amount
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    // Current score value
    int score_; ///< The player's current score
};

#endif // SCORE_H