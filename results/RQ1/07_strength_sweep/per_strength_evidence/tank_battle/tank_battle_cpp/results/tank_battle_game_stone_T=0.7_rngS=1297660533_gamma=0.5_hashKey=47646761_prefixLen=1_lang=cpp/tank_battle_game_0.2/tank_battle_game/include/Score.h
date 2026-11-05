#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game.
 * 
 * The Score class keeps track of the player's score and the number of
 * tanks destroyed during the game.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and the number of destroyed tanks to zero.
     */
    Score();

    /**
     * @brief Updates the score when a tank is destroyed.
     * 
     * Increases the score by a fixed amount and increments the count of
     * destroyed tanks.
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
     * @return The number of tanks destroyed
     */
    int get_destroyed_tanks() const;

private:
    int score_;              ///< The current score
    int destroyed_tanks_;    ///< The number of tanks destroyed
};

#endif // SCORE_H