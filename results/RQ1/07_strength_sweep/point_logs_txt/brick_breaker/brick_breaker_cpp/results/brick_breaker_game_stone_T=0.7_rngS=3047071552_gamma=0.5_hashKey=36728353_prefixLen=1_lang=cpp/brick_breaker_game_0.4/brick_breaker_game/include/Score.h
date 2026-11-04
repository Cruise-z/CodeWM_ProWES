#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the Pong game
 * 
 * This class encapsulates the score tracking functionality,
 * allowing for score updates and retrieval.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default initial score of 0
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
     * Increases the current score by the specified amount.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H