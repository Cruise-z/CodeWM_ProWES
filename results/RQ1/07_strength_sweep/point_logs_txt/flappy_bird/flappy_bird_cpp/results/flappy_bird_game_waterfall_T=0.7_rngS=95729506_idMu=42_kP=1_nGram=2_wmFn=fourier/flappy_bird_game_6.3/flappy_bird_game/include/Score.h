#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the scoring system in the game
 * 
 * This class encapsulates the behavior and state of the score tracking,
 * including incrementing points and retrieving the current score.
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
     * when the bird successfully passes through a pipe.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    int score_value;  ///< Current score value
};

#endif // SCORE_H