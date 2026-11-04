#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system that keeps track of the player's score and the number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Get the current score.
     * @return Current score
     */
    int get_score() const;

    /**
     * @brief Update the score by adding the specified points.
     * @param points Points to add to the score
     */
    void update(int points);

private:
    int score_;  //!< Current score
};

#endif // SCORE_H