#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score class manages the game score.
 * 
 * This class encapsulates the scoring logic for the game,
 * including tracking the current score and updating it based on game events.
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
     * @brief Destroy the Score object
     */
    ~Score() = default;

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

    /**
     * @brief Update the score based on a brick destruction
     * 
     * This method increases the score when a brick is destroyed.
     * Each brick destroyed typically adds a fixed point value.
     */
    void update();

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H