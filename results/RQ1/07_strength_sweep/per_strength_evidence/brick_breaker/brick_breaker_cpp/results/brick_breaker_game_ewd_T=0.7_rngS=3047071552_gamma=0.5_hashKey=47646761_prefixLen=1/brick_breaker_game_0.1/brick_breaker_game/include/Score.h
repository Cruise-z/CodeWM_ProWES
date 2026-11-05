#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Handles score tracking in the Pong game
 * 
 * The Score class manages the player's score, providing functionality
 * to update the score and retrieve the current score value.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default value
     * 
     * Creates a score object initialized to 0.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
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