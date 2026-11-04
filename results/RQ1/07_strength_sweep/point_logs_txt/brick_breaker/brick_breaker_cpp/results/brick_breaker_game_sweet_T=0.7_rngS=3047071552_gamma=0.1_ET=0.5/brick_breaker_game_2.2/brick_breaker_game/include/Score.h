#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class keeps track of the player's score and provides methods
 * to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with default score of 0
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount
     * 
     * @param points Number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H