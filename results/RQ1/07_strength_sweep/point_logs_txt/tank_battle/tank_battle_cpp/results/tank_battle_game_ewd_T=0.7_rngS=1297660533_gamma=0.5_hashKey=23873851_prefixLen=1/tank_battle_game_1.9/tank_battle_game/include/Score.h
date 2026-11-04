#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the scoring logic, allowing for score updates
 * and retrieval. It provides a simple interface for tracking points
 * earned during gameplay.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H