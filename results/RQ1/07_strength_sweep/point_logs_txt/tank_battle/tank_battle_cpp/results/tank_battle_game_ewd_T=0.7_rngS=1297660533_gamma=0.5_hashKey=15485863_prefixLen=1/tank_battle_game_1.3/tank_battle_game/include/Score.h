#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Represents the scoring system in the game
 * 
 * This class manages the player's score and tracks the number of tanks destroyed.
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
     * @brief Update the score by a given amount
     * 
     * This method adds the specified points to the current score.
     * 
     * @param points The number of points to add (can be negative)
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

    /**
     * @brief Increment the tank destruction count
     * 
     * This method increases the count of destroyed tanks by one.
     */
    void increment_tanks_destroyed();

private:
    int score_;              ///< Current game score
    int tanks_destroyed_;    ///< Number of tanks destroyed
};

#endif // SCORE_H