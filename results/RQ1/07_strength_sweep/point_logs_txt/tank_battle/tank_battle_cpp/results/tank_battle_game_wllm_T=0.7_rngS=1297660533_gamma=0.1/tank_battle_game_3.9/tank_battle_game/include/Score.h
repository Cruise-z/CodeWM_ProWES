#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and the number of
 * enemy tanks destroyed. It provides methods to update the score based
 * on game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with initial score of 0.
     * 
     * Initializes the scoring system with a base score of zero and
     * zero destroyed tanks count.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increases the score by a fixed amount and increments the destroyed
     * tanks counter. This method should be called whenever an enemy tank
     * is successfully destroyed.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score value
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The count of destroyed tanks
     */
    int get_destroyed_tanks() const;

private:
    int score_;              ///< Current score value
    int destroyed_tanks_;    ///< Number of tanks destroyed
    static constexpr int kPointsPerTank = 100; ///< Points awarded per destroyed tank
};

#endif // SCORE_H