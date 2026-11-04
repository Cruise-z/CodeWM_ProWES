#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Tracks and updates the player's score in the Pong game
 * 
 * This class manages the score state and provides methods to update and retrieve
 * the current score value.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with initial score of 0
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Get the current score points
     * 
     * @return int Current score
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H