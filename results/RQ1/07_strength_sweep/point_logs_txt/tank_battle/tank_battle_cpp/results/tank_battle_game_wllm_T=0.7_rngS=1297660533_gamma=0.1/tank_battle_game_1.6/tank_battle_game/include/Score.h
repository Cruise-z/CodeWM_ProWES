#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class handles updating and tracking the player's score
 * based on game events such as destroying tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object.
     * 
     * Initializes the score to zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score by adding points.
     * 
     * @param points The number of points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score
     */
    int get_score() const;

private:
    // Current score value
    int score_;  ///< The accumulated score
};

#endif // SCORE_H