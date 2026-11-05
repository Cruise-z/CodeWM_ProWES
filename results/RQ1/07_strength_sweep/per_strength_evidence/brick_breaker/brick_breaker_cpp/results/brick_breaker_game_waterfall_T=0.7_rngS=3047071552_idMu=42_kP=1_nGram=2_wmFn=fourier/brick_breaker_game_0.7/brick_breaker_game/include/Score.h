#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class handles the scoring logic for the Pong game,
 * including updating the score when bricks are destroyed
 * and retrieving the current score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a brick is destroyed
     * 
     * Increases the score by a fixed amount when a brick is destroyed.
     * This method should be called whenever a brick is successfully hit
     * by the ball and marked as destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getScore() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H