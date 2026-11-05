#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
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
     * @brief Update the score based on whether a hit occurred
     * @param hit True if projectile hit a target, false otherwise
     */
    void update(bool hit);

    /**
     * @brief Get the current score
     * @return The current score value
     */
    int get_score() const;

private:
    int score_;  ///< The current score value
};

#endif // SCORE_H