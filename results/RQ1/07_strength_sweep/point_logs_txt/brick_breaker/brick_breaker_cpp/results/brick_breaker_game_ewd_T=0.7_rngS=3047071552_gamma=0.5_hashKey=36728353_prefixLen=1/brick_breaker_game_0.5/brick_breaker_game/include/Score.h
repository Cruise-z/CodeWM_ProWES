#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score in the Pong game
 * 
 * This class encapsulates the scoring logic for the game,
 * allowing for score updates and retrieval.
 */
class Score {
private:
    int score_; ///< Current score value

public:
    /**
     * @brief Construct a new Score object with default value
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
     * @param points Points to add to the current score
     */
    void update(int points);
};

#endif // SCORE_H