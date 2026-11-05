#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class handles score tracking and updating during gameplay.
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
     * @brief Update the score by adding points
     * 
     * @param points The number of points to add to the current score
     * @return void
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int getPoints() const;

private:
    // Current score value
    int points_;
};

#endif // SCORE_H