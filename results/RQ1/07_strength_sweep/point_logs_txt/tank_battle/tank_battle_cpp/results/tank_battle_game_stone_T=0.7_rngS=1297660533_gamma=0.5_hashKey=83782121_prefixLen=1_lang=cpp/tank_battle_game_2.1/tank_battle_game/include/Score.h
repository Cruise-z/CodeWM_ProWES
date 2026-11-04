#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class tracks the player's score and the number of tanks destroyed.
 * It provides methods to update the score based on game events.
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
     * @brief Updates the score based on game events
     * 
     * This method should be called whenever a scoring event occurs,
     * such as destroying an enemy tank. It increases the score by a
     * predetermined amount.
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
     * @return int The number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;              ///< Current score value
    int tanks_destroyed_;    ///< Number of tanks destroyed
};

#endif // SCORE_H