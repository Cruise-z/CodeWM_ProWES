#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class keeps track of the player's score and updates it based on game events
 */
class Score {
private:
    int score_;  ///< Current score value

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
     * @brief Update the score by adding the specified points
     * 
     * This method adds the given points to the current score
     * @param points The points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;
};

#endif // SCORE_H