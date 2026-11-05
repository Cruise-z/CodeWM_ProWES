#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score and the number of tanks destroyed.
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
     * @param points Points awarded for destroying a tank
     */
    void update(int points = 100);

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
    int score_;
    int tanks_destroyed_;
};

#endif // SCORE_H