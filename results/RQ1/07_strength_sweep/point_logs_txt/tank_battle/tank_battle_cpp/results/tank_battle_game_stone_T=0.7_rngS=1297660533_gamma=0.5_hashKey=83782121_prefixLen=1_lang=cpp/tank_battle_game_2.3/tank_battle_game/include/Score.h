#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number
 * of tanks destroyed during the game.
 */
class Score {
public:
    /**
     * @brief Constructs a new Score object
     * 
     * Initializes the score to zero and sets the destroyed tanks count to zero.
     */
    Score();

    /**
     * @brief Updates the score
     * 
     * Increments the score by a predefined amount and increases the count
     * of destroyed tanks. This method should be called when a tank is destroyed.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed
     */
    int get_destroyed_tanks() const;

private:
    int score_;           ///< Current score value
    int destroyed_tanks_; ///< Number of tanks destroyed
};

#endif // SCORE_H