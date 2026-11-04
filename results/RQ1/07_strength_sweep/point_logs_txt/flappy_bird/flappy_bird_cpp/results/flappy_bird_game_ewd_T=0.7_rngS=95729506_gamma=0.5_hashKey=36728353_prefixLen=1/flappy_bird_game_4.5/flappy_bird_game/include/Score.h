#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system in the Flappy Bird game
 * 
 * The Score class tracks and updates the player's score based on
 * the bird passing through pipes.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object
     * 
     * Initializes the score to zero
     */
    Score();

    /**
     * @brief Updates the score when the bird passes a pipe
     * 
     * This method should be called when the bird successfully passes
     * through a pipe gap to increment the score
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