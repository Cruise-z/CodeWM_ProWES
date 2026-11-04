#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class encapsulates the scoring logic for the Pong game,
 * including tracking the current score and updating it based on game events.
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
     * This method increases the score by a fixed amount when a brick is destroyed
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
     */
    void reset();

private:
    // Current score value
    int score_;
};

#endif // SCORE_H