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
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score
     * 
     * @return int Current score value
     */
    int get_points() const;

private:
    int points_;  ///< Current score value
};

#endif // SCORE_H