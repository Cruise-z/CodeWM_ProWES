#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the Flappy Bird game
 * 
 * The Score class tracks the player's score based on successful pipe passes
 * and provides methods to update and retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Updates the score
     * 
     * This function should be called when the bird successfully passes a pipe.
     * It increments the internal score counter.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return int The player's current score
     */
    int getScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H