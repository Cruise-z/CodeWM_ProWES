#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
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
     * Increases the score by the points awarded for destroying a tank
     * and increments the count of destroyed tanks.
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
     * @return The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;              ///< The current score
    int tanks_destroyed_;    ///< The number of tanks destroyed
};

#endif // SCORE_H