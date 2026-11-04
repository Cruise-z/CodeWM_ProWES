#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Represents the scoring system in the game
 * 
 * This class keeps track of the player's score and the number of tanks destroyed.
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
     * This method increments the score and the destroyed tank count.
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
    int score_;          ///< Current score
    int destroyed_tanks_;///< Number of tanks destroyed
};

#endif // SCORE_H