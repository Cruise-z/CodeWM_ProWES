#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and the number of tanks destroyed.
 * It provides methods to update the score based on game events.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Destroy the Score object
     */
    ~Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * This method increases the score by a fixed amount when a tank is destroyed.
     * It also increments the destroyed tanks counter.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int The current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int The number of tanks destroyed
     */
    int get_destroyed_tanks() const;

private:
    int score_;              ///< Current score
    int destroyed_tanks_;    ///< Number of tanks destroyed
};

#endif // SCORE_H