#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update and retrieve the current score.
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
     * @brief Update the current score by adding the specified points
     * 
     * This method adds the given points to the current score.
     * 
     * @param points The points to add to the current score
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
    int score_; ///< Current score value
};

#endif // SCORE_H