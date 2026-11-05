#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class keeps track of the player's score and the number of
 * enemy tanks destroyed during gameplay.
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
     * Increases the score based on game events such as destroying an enemy tank.
     * This method should be called whenever a scoring event occurs.
     */
    void update();

    /**
     * @brief Gets the current score
     * 
     * @return The current score value
     */
    int get_score() const;

    /**
     * @brief Gets the number of tanks destroyed
     * 
     * @return The number of enemy tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current score value
    int tanks_destroyed_; ///< Number of enemy tanks destroyed
};

#endif // SCORE_H