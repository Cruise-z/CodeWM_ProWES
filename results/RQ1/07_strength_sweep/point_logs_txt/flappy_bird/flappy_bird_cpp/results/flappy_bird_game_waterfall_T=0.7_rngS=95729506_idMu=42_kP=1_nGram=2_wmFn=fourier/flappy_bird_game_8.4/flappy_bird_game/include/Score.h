#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the game
 * 
 * This class encapsulates the behavior and state of the score,
 * including incrementing points when the bird passes pipes.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Update the score when the bird passes a pipe
     * 
     * Increases the score by one point.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H