#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class keeps track of the player's score in the Pong game.
 * It handles score updates and provides methods to retrieve the current score.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a brick is destroyed.
     * 
     * This method increases the score by a fixed amount when a brick is destroyed.
     */
    void update();

    /**
     * @brief Get the current score.
     * 
     * @return int The current score.
     */
    int getScore() const;

    /**
     * @brief Reset the score to zero.
     */
    void reset();

private:
    // Score tracking
    int score_; /**< Current score */
    static constexpr int kPointsPerBrick = 10; /**< Points awarded per brick destroyed */
};

#endif // SCORE_H