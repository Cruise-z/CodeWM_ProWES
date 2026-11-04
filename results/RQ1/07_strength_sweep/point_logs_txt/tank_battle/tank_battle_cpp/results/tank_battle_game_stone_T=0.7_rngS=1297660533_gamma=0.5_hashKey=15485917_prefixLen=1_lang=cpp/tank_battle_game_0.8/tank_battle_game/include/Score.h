#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update the score based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * This method increases the current score by the specified amount.
     * 
     * @param points The number of points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * This method returns the current score value.
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H