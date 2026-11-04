#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * This class handles score tracking and updates for the game.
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
    ~Score() = default;

    /**
     * @brief Update the score
     * 
     * Adds points to the current score.
     * 
     * @param points The points to add
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_points() const;

private:
    int points_; ///< Current score
};

#endif // SCORE_H