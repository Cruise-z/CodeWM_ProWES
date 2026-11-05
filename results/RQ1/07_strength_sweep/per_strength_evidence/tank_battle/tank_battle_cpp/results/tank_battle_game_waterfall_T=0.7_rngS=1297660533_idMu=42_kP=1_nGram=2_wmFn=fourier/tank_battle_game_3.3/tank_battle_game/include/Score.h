#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Class representing the scoring system
 * 
 * This class manages the player's score and tracks the number of tanks destroyed.
 */
class Score {
private:
    int score_;  ///< Current score value

public:
    /**
     * @brief Construct a new Score object with zero score
     */
    Score();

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

    /**
     * @brief Reset the score to zero
     */
    void reset();
};

#endif // SCORE_H