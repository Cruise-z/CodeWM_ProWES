#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class encapsulates the scoring logic, keeping track of the
 * player's current score and providing methods to update it.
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
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

    /**
     * @brief Update the score by adding the specified points
     * 
     * This method adds the given points to the current score.
     * 
     * @param points The points to add to the score
     */
    void update(int points);

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H