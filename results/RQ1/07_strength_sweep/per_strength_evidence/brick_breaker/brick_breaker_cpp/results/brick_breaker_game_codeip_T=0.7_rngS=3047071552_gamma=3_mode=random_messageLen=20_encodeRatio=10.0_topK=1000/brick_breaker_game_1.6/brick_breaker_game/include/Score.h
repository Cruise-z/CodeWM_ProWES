#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score tracking class
 * 
 * This class handles the scoring logic for the game,
 * allowing the score to be updated and retrieved.
 */
class Score {
private:
    int score_;  ///< Current score value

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
     * @return int The current score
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