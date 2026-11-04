#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of
 * enemy tanks destroyed. It provides methods to update the score based
 * on game events and retrieve the current score information.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance with default values
     */
    Score();

    /**
     * @brief Updates the score based on game events
     * 
     * This method increases the score when a tank is destroyed or other
     * scoring events occur. The amount added to the score depends on
     * the type of event.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return int The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current score value
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H