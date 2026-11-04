#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Implements the scoring system for the game.
 * 
 * This class keeps track of the player's score and the number of
 * tanks destroyed.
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
     * @return Current score as an integer
     */
    int get_score() const;

    /**
     * @brief Update the score by incrementing it by 1
     */
    void update();

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H