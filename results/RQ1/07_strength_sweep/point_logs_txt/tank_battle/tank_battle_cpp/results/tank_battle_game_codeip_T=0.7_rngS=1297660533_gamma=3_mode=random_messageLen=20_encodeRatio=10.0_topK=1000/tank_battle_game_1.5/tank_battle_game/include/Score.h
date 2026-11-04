#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system that tracks the player's score and number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with zero initial score.
     */
    Score();

    /**
     * @brief Get the current score.
     * 
     * @return int Current score
     */
    int get_score() const;

    /**
     * @brief Update the score by adding points.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

private:
    int score_;  //!< Current score
};

#endif // SCORE_H