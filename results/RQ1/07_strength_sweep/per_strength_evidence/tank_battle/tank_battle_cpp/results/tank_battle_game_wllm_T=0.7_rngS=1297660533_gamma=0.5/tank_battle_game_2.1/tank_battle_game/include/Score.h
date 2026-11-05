#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game.
 * 
 * The Score class keeps track of the player's score and the number of 
 * tanks destroyed. It provides methods to update the score based on game events.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score instance.
     * 
     * Initializes the score to zero and sets the destroyed tanks count to zero.
     */
    Score();

    /**
     * @brief Updates the score based on game events.
     * 
     * This method should be called when a tank is destroyed to increment the score.
     * The exact scoring rules can be implemented here.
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
    int score_;           /**< Current score value */
    int destroyed_tanks_; /**< Number of tanks destroyed */
};

#endif // SCORE_H