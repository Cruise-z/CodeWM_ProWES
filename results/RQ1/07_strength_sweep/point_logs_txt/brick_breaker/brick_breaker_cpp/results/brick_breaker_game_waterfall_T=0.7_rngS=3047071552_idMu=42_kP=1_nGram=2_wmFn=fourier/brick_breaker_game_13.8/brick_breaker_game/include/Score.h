#ifndef SCORE_H
#define SCORE_H

/**
 * @file Score.h
 * @brief Header file for the Score class that manages the game score.
 * 
 * This file declares the Score class which handles the player's score
 * in the Pong game, providing methods to update and retrieve the current score.
 */

/**
 * @class Score
 * @brief Manages the score of the Pong game.
 * 
 * The Score class keeps track of the player's current score and provides
 * methods to update it based on game events such as destroying bricks.
 */
class Score {
private:
    int points_;  ///< Current score points

public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Destroy the Score object.
     */
    ~Score() = default;

    /**
     * @brief Update the score by adding points.
     * 
     * Increases the current score by the specified number of points.
     * 
     * @param points Number of points to add to the score
     * @return void
     */
    void update(int points);

    /**
     * @brief Get the current score.
     * 
     * @return int The current score points
     */
    int get_score() const;
};

#endif // SCORE_H