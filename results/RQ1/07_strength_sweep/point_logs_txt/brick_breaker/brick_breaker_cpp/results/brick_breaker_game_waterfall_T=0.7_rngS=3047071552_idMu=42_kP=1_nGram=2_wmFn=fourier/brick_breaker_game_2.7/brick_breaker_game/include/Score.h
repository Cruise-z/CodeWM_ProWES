#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Manages the score in the Pong game
 * 
 * This class handles the tracking and updating of the player's score
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with initial score of zero
     */
    Score();

    /**
     * @brief Get the current score
     * 
     * @return int Current score points
     */
    int getPoints() const;

    /**
     * @brief Update the score by adding points
     * 
     * @param points Points to add to the current score
     */
    void update(int points);
};

#endif // SCORE_H