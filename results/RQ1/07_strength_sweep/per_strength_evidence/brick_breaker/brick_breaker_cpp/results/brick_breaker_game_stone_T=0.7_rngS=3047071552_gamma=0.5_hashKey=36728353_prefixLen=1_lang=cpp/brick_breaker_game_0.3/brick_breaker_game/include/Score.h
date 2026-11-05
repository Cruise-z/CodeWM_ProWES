#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class handles the scoring logic for the game,
 * including updating the score and retrieving the current points.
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
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount.
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int getPoints() const;

private:
    // Current score
    int points_;
};

#endif // SCORE_H