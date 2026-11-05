#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class tracks the player's score and the number of enemy tanks destroyed.
 * It provides methods to update the score based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     * 
     * Initializes the score tracking system with a starting score of zero
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score based on a successful hit
     * 
     * Increases the score by a fixed amount when a tank is successfully hit
     * 
     * @param points The number of points to add to the score
     */
    void update(int points = 100);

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
    int score_;              ///< Current score value
    int tanks_destroyed_;    ///< Number of tanks that have been destroyed
};

#endif // SCORE_H