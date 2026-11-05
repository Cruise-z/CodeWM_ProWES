#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the scoring logic including tracking
 * the current score and updating it based on game events.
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
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Update the score by adding the specified points
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

private:
    int score_;  ///< Current score of the game
};

#endif // SCORE_H