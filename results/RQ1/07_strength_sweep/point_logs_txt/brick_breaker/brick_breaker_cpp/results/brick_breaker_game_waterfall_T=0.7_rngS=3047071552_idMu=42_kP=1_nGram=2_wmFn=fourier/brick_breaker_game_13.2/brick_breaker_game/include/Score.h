#ifndef SCORE_H
#define SCORE_H

/**
 * @file Score.h
 * @brief Header file for the Score class that manages the game score.
 */

/**
 * @class Score
 * @brief Manages the score of the Pong game.
 * 
 * This class keeps track of the player's score and provides methods to
 * update and retrieve the current score.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with initial score of 0.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score() = default;

    /**
     * @brief Update the score by adding points.
     * 
     * @param points Points to add to the current score
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score points
     */
    int getPoints() const;

    /**
     * @brief Reset the score to zero.
     */
    void reset();
};

#endif // SCORE_H