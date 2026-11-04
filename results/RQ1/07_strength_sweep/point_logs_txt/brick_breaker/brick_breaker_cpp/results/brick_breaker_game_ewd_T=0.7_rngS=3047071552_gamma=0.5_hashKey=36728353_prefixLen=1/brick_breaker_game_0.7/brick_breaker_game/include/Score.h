#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * The Score class handles updating and retrieving the player's score.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;

    /**
     * @brief Update the score
     * 
     * Adds the specified points to the current score
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H