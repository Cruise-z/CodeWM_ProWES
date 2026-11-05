#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the player's score in the game
 * 
 * This class handles score tracking, updating, and retrieval
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero
     */
    void reset();

private:
    // Current score value
    int score_;  /**< Player's current score */
};

#endif // SCORE_H