#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of 
 * tanks destroyed. It provides methods to update the score based on game events.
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
     * This method handles score updates, such as awarding points for 
     * destroying tanks or completing objectives.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return The current score as an integer
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return The number of tanks destroyed as an integer
     */
    int get_tanks_destroyed() const;

private:
    int score_;              ///< Current score
    int tanks_destroyed_;    ///< Number of tanks destroyed
};

#endif // SCORE_H