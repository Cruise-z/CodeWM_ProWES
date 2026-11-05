/*
 * Score.h
 *
 * Header file for the Score class which manages the game score.
 * This class provides methods to update and retrieve the current score.
 */

#ifndef SCORE_H
#define SCORE_H

/**
 * @brief Class managing the game score.
 *
 * The Score class keeps track of the player's current score
 * and provides methods to update it.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with zero points.
     */
    Score();

    /**
     * @brief Update the score by adding points.
     *
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     *
     * @return int Current score points
     */
    int getPoints() const;
};

#endif // SCORE_H