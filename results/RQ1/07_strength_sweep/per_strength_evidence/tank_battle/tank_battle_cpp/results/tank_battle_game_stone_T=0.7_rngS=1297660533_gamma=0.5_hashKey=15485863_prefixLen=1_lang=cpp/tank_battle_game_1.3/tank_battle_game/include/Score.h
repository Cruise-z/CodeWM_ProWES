#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the game
 * 
 * The Score class handles tracking the player's score and the number
 * of enemy tanks destroyed during gameplay.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial values
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * This method increments the score by a fixed amount when a tank is destroyed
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
    int score_;           ///< Current score value
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H