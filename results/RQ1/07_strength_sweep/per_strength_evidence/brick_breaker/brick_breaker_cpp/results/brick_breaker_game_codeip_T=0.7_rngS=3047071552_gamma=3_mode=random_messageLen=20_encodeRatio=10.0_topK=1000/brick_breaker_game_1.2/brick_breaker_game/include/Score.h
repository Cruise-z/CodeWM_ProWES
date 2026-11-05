#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Handles scoring in the game
 * 
 * The Score class manages the player's score, providing functionality
 * to update and retrieve the current score.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current score points
     */
    int getPoints() const;

    /**
     * @brief Update the score
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H