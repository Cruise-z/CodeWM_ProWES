#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and the number of
 * enemy tanks destroyed during the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * Increases the score by a fixed amount when an enemy tank is destroyed.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score value
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The count of destroyed tanks
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current player score
    int tanks_destroyed_; ///< Number of enemy tanks destroyed
};

#endif // SCORE_H