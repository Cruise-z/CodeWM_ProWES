#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Represents the scoring system in the game
 * 
 * This class manages the player's score and tracks the number of tanks destroyed.
 * It provides methods to update the score and retrieve the current score value.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * Returns the current score value.
     * 
     * @return int Current score
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H