#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the scoring system for the tank game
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
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int Number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current score
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H