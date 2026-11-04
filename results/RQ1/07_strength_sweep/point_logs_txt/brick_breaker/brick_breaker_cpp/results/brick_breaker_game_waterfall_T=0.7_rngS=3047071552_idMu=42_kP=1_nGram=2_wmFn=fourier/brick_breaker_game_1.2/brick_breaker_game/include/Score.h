#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * The Score class keeps track of the player's current score
 * and provides methods to update and retrieve the score.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object with zero points
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);
};

#endif // SCORE_H