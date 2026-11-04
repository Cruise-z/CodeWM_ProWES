#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class keeps track of the player's score and provides methods to update it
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
     * Increases the score by the specified amount
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getScore() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H