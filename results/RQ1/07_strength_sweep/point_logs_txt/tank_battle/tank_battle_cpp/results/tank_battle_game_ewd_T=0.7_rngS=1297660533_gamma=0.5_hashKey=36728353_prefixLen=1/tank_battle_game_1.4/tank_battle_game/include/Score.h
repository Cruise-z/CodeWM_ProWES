#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and provides methods
 * to update the score based on game events such as destroying tanks.
 */
class Score {
private:
    int score_;    ///< Current score value

public:
    /**
     * @brief Construct a new Score object with zero initial score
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
     * @return int Current score value
     */
    int get_score() const;
};

#endif // SCORE_H