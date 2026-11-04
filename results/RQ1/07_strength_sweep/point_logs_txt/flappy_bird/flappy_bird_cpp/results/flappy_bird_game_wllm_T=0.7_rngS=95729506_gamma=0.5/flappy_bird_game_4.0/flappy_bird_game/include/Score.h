#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score tracking class
 * 
 * This class handles the scoring logic for the Flappy Bird game,
 * including updating the score when the bird passes pipes.
 */
class Score {
public:
    /**
     * @brief Constructor for Score
     * 
     * Initializes the score with a default value of 0.
     */
    Score();

    /**
     * @brief Update the score
     * 
     * This method increments the score when the bird successfully passes a pipe.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero
     * 
     * This method sets the score back to its initial state.
     */
    void reset();

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H