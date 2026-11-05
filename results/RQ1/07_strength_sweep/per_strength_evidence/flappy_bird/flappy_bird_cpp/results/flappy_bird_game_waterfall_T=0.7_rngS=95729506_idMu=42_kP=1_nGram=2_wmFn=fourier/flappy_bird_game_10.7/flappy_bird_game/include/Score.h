#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the game score and scoring logic.
 * 
 * This class encapsulates the behavior and state of the game score,
 * including updating the score when the bird passes pipes.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score when the bird passes a pipe.
     * 
     * This method increments the score when a pipe is successfully passed.
     */
    void update();

    /**
     * @brief Get the current score.
     * 
     * @return int The current game score.
     */
    int getScore() const;

private:
    int score;  ///< Current game score
};

#endif // SCORE_H