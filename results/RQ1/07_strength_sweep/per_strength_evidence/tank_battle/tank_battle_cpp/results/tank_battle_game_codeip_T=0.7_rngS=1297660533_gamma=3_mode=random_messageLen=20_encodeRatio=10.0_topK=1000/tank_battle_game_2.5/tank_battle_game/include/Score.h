#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system to track player's score and destroyed tanks count.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with zero initial score.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * @return Current score
     */
    int get_score() const;

private:
    int score_; /**< Current score */
};

#endif // SCORE_H