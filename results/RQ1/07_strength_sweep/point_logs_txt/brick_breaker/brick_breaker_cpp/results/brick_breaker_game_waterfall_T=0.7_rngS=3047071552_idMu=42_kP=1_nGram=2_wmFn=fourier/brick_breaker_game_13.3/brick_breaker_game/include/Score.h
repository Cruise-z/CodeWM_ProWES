#ifndef SCORE_H
#define SCORE_H

/**
 * @file Score.h
 * @brief Header file for the Score class that manages the player's score in the Pong game.
 * 
 * This file declares the Score class which handles the score tracking,
 * updating, and retrieval for the Pong game.
 */

/**
 * @class Score
 * @brief Manages the score tracking for the Pong game.
 * 
 * The Score class provides methods to initialize, update, and retrieve
 * the player's current score in the game.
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
    int getPoints() const;
};

#endif // SCORE_H