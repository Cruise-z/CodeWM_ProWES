#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score manages the player's score and tracks destroyed tanks.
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
     * @brief Update the score by adding points
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * @return Current score
     */
    int get_score() const;

private:
    int score_;  //!< Current score
};

#endif // SCORE_H