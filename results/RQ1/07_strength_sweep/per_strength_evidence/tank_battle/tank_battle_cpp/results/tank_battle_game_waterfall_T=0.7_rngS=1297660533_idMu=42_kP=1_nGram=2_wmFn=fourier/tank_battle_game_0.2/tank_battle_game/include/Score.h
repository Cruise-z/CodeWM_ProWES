#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the scoring logic, keeping track of the player's score
 * and handling updates when tanks are destroyed.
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
     * This method adds the specified points to the current score.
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