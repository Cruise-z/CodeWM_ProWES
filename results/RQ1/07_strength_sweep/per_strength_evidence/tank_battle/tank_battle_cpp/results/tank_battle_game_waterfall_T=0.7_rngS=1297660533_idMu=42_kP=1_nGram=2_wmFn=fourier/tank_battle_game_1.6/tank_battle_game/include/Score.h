#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score and the number of tanks destroyed.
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
     * This method increments the score and the count of destroyed tanks.
     */
    void update();

    /**
     * @brief Get the current score
     * 
     * @return int the current score
     */
    int get_score() const;

    /**
     * @brief Get the number of tanks destroyed
     * 
     * @return int the number of tanks destroyed
     */
    int get_tanks_destroyed() const;

private:
    int score_;           ///< Current player score
    int tanks_destroyed_; ///< Number of tanks destroyed
};

#endif // SCORE_H