#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class handles score tracking and updating logic.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int The current points
     */
    int getPoints() const;

    /**
     * @brief Update the score
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H