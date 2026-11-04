#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Scoring system class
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
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int get_score() const;

private:
    int score_;  ///< Current score of the player
};

#endif // SCORE_H