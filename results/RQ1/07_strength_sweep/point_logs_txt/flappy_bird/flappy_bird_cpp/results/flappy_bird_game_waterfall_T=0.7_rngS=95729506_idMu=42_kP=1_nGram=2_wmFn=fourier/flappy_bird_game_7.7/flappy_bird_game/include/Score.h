#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the game
 * 
 * This class encapsulates the behavior and state of the score tracking,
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
     * @brief Update the score
     * 
     * Increments the score by one point. This method should be called
     * when the bird successfully passes a pipe.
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