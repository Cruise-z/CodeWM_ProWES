#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
 * 
 * The Score class keeps track of the player's score and the number of tanks destroyed.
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
     * This method increments the score by a fixed amount and increases the count
     * of destroyed tanks.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int Number of destroyed tanks
     */
    int get_destroyed_tanks() const;

private:
    int score_;           ///< Current score value
    int destroyed_tanks_; ///< Number of tanks destroyed
    static constexpr int kPointsPerTank_ = 100; ///< Points awarded per destroyed tank
};

#endif // SCORE_H