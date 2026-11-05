#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system that keeps track of the player's score and number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with zero initial score.
     */
    Score();

    /**
     * @brief Update the score by adding the specified points.
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * @return Current score
     */
    int get_score() const;

private:
    int score_;  //!< Current score
};

#endif // SCORE_H