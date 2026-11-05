#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class tracks the player's score and provides methods to update
 * the score based on game events such as destroying tanks.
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
     * 
     * @param points The number of points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H