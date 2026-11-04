#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class encapsulates the scoring logic, keeping track of the
 * player's current score and providing methods to update it.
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
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return Current score as an integer
     */
    int get_score() const;

private:
    // Current score value
    int score_;
};

#endif // SCORE_H