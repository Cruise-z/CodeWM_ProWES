#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Score keeps track of the player's score and number of tanks destroyed.
 *        It implements the scoring rules for the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Update the score by adding points
     * 
     * This method implements the scoring rule where points are added
     * when a tank is destroyed by a projectile.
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