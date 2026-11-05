#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles updating and tracking the player's score
 * based on game events such as tank destructions.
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
     * @brief Update the score by adding the specified points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

private:
    int score_; ///< Current score value
};

#endif // SCORE_H