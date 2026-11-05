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
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and the destroyed tanks count to zero.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increases the score by a fixed amount and increments the destroyed
     * tanks counter.
     */
    void update();

    /**
     * @brief Gets the current score.
     * 
     * @return The current score
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed.
     * 
     * @return The number of destroyed tanks
     */
    int get_destroyed_tanks() const;

private:
    int score_;              ///< Current game score
    int destroyed_tanks_;    ///< Number of tanks destroyed
};

#endif // SCORE_H