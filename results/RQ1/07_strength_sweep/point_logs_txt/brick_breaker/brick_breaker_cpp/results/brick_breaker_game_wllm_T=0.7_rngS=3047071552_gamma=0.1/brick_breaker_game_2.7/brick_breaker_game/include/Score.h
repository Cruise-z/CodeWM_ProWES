#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the player's score in the Pong game
 * 
 * This class handles score tracking, updating, and retrieval for the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     * 
     * Initializes the score counter to zero points.
     */
    Score();

    /**
     * @brief Destroy the Score object
     * 
     * Cleans up any resources managed by the score tracker.
     */
    ~Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current point total
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Number of points to add
     */
    void update(int points);

private:
    // Current score value
    int points_;  /**< Total points accumulated */
};

#endif // SCORE_H