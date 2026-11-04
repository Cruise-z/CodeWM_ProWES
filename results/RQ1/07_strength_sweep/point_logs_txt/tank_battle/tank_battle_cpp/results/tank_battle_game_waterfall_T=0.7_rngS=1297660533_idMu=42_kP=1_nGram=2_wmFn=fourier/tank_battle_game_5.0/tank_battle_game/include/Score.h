#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Implements the scoring system for the tank game.
 *        Keeps track of the player's score and number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Update the score by adding points
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * @return Current score as an integer
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H