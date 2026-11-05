#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Handles score tracking and updates
 * 
 * The Score class manages the player's score, providing functionality
 * to update the score based on game events such as brick destruction.
 */
class Score {
private:
    int points_; ///< Current score points

public:
    /**
     * @brief Construct a new Score object
     * 
     * @param initial_points Initial score value (default: 0)
     */
    explicit Score(int initial_points = 0);

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;

    /**
     * @brief Update the score
     * 
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);
};

#endif // SCORE_H