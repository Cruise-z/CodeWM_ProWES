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
     * Initializes the score counter and tank destruction count to zero.
     */
    Score();

    /**
     * @brief Updates the score based on a tank destruction event.
     * 
     * Increases the score by a fixed amount when an enemy tank is destroyed.
     * Also increments the tank destruction counter.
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
    int get_tanks_destroyed() const;

private:
    int score_;              ///< Current score value
    int tanks_destroyed_;    ///< Number of tanks destroyed
};

#endif // SCORE_H