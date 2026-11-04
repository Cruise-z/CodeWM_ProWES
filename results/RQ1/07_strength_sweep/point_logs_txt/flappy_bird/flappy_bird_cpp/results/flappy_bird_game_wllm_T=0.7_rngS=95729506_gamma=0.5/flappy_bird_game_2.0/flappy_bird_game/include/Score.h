#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score calculation class
 * 
 * This class handles the scoring logic for the Flappy Bird game,
 * including updating the score when the bird passes pipes.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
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
     * @return int The current score
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero
     * 
     * This method resets the score back to zero, typically called at the start of a new game.
     */
    void reset();

private:
    int current_score;  ///< Current score value
};

#endif // SCORE_H