#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the game
 * 
 * This class encapsulates the score tracking functionality,
 * providing methods to update the score and retrieve the current value.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with default score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified number of points.
     * 
     * @param points Number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getPoints() const;

private:
    // Current score value
    int points_;  ///< The player's current score
};

#endif // SCORE_H