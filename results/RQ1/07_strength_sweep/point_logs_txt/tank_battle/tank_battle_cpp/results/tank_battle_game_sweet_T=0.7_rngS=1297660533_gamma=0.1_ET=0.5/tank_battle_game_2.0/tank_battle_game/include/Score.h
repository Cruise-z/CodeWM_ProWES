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
     * @brief Constructs a new Score instance with zero score and destroyed tanks count.
     * 
     * Initializes the scoring system with default values.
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
     * @return The count of destroyed tanks
     */
    int get_destroyed_tanks() const;

private:
    int score_;           ///< The current score value
    int destroyed_tanks_; ///< The number of tanks destroyed
};

#endif // SCORE_H