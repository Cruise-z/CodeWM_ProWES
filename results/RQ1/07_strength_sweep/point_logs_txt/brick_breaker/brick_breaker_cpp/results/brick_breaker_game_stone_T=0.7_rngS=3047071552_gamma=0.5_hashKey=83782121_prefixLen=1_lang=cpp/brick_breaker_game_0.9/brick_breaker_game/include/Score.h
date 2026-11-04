#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class tracks and updates the player's score throughout the game.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default value
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int getScore() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);
};

#endif // SCORE_H