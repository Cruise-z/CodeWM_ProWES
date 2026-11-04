#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the Flappy Bird game
 * 
 * The Score class tracks and updates the player's score based on successful
 * pipe crossings. It provides methods to increment the score and retrieve
 * the current score value.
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
     * Increments the score by one point. This function should be called
     * each time the bird successfully passes through a pipe.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H