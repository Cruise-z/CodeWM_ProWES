#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system for tracking player's score and destroyed tanks
 * 
 * This class encapsulates the scoring logic including updating the score
 * and retrieving the current score value.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the current score by adding the given points
     * 
     * @param points Points to add to the current score (can be negative)
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H