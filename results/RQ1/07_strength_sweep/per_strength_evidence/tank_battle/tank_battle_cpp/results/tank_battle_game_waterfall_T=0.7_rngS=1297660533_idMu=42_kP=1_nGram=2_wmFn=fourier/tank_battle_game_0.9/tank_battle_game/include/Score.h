#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Represents the scoring system in the game
 * 
 * The Score class manages the player's score and tracks the number
 * of tanks destroyed. It provides methods to update the score and
 * retrieve the current score value.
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
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return Current score value
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H