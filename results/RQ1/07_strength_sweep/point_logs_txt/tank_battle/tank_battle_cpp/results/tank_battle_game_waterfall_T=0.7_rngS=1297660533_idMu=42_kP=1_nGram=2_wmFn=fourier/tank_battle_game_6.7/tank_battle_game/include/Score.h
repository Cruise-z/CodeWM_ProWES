#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system for tracking game points
 * 
 * This class encapsulates the behavior of the scoring system
 * including initializing score and updating it based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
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

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H