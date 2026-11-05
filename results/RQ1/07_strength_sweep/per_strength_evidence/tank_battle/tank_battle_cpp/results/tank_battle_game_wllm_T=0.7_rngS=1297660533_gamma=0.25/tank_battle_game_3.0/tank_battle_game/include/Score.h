#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the game score and tracks destroyed tanks.
 * 
 * The Score class encapsulates the scoring system, including tracking
 * the player's score and the number of enemy tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and sets the destroyed tank count to zero.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increments the score by a fixed amount and increases the destroyed tank count.
     * This method should be called when a projectile successfully collides with a tank.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value.
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The count of destroyed tanks.
     */
    int get_destroyed_tanks() const;

private:
    int score_;              ///< Current score value
    int destroyed_tanks_;    ///< Number of tanks destroyed
};

#endif // SCORE_H