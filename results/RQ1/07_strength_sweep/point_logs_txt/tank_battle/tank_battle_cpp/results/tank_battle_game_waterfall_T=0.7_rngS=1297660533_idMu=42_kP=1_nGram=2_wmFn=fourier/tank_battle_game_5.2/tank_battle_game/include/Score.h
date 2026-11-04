#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system for tracking player's score and destroyed tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Get the current score
     * @return Current score as an integer
     */
    int get_points() const;

    /**
     * @brief Update the score by adding points
     * @param points Points to add to the current score
     */
    void update(int points);

private:
    int points_;  ///< Current score value
};

#endif // SCORE_H