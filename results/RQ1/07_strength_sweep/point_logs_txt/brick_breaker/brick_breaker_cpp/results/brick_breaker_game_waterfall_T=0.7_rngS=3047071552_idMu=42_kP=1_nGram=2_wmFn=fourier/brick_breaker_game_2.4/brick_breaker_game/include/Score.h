#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score tracking class
 * 
 * Manages the player's score in the game, providing methods to update and retrieve
 * the current score.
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
    ~Score();

    /**
     * @brief Update the score
     * 
     * Adds points to the current score.
     * 
     * @param points Points to add to the score
     * @return void
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int getPoints() const;

private:
    // Current score value
    int points_;
};

#endif // SCORE_H