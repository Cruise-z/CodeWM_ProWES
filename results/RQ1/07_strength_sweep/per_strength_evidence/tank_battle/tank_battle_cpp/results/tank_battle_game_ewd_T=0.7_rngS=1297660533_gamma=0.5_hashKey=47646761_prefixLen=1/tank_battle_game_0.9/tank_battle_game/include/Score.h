#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class encapsulates the scoring logic including
 * tracking the current score and updating it based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    int score_; ///< Current score value
};

#endif // SCORE_H