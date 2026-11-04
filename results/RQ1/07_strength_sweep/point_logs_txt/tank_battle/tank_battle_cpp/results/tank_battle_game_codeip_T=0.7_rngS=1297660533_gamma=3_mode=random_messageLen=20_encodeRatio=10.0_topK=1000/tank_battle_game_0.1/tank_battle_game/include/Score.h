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
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding the specified points
     * 
     * @param points The points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H