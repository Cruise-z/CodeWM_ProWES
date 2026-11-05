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
    int score_;  ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default score of 0
     * 
     * Initializes the score to zero.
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
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H