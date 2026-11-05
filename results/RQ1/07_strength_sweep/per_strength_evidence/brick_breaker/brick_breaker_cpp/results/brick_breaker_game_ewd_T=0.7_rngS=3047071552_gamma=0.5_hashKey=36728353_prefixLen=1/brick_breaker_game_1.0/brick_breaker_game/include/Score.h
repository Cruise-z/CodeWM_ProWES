#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score
 * 
 * The Score class handles updating and tracking the player's score
 * throughout the game.
 */
class Score {
private:
    int points;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with default value
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score by adding points
     * 
     * Increases the current score by the specified amount
     * 
     * @param points_to_add Number of points to add to the score
     */
    void update(int points_to_add);

    /**
     * @brief Get the current score
     * 
     * @return int The current score points
     */
    int getPoints() const;
};

#endif // SCORE_H