#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score in the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of 0
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score
     */
    int get_points() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

private:
    int points_;
};

#endif // SCORE_H