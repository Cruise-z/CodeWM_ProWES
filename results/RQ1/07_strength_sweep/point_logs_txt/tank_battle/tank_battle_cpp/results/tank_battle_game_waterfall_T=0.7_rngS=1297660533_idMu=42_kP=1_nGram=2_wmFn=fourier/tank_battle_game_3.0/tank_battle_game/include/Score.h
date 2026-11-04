#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score and number of tanks destroyed.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Update the score when a tank is destroyed
     * 
     * This method increases the score by a fixed amount when a tank is destroyed.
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