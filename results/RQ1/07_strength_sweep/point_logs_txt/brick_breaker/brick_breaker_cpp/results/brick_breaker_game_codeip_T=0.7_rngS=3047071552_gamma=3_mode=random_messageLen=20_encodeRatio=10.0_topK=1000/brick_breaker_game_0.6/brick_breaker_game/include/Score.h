#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the scoring system for the game,
 * providing functionality to track and update the player's score.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default value
     * 
     * Initializes the score to 0.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int getScore() const;

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H