#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Implements the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score
     * 
     * This method increments the score by one each time it's called.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int getScore() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H