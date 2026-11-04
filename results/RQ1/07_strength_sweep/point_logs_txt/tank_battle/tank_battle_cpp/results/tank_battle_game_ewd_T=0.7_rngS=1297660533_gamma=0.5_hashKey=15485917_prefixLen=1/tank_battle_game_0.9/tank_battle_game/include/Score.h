#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class handles updating and retrieving the player's score
 * based on game events such as destroying enemy tanks.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with zero initial score.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score();

    /**
     * @brief Update the score by adding points.
     * 
     * @param points The number of points to add to the current score.
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

private:
    int score_;  ///< Current score value
};

#endif // SCORE_H