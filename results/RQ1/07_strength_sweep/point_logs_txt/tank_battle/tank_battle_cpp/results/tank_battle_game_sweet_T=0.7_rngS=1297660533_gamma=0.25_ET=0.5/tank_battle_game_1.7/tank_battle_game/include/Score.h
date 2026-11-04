#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * This class encapsulates the game's scoring logic, tracking points
 * earned by the player through game events such as destroying tanks.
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
     * Adds the specified points to the current score.
     * 
     * @param points Points to add to the score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * Returns the total points accumulated by the player.
     * 
     * @return int The current score
     */
    int get_points() const;

private:
    int points_;  ///< Current score accumulated by the player
};

#endif // SCORE_H