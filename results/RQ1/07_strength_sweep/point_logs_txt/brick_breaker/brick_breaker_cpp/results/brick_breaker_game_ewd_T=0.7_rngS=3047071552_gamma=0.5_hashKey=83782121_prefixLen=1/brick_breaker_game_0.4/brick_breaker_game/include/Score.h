#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class keeps track of the player's score and provides methods
 * to update and retrieve the current score.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object with zero points
     * 
     * Initializes the score to zero points.
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified number of points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;
};

#endif // SCORE_H