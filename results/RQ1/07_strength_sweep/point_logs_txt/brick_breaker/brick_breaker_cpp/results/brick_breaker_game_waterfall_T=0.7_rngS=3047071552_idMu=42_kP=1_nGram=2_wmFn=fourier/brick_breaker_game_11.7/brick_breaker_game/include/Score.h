#ifndef SCORE_H
#define SCORE_H

/**
 * @file Score.h
 * @brief Header file for the Score class.
 * 
 * This file declares the Score class which manages the player's score
 * in the Pong game. It provides methods to update the score and retrieve
 * the current score value.
 */

/**
 * @class Score
 * @brief Manages the player's score in the Pong game.
 * 
 * The Score class keeps track of the current score and provides methods
 * to update it. It encapsulates the scoring logic and ensures consistent
 * score management throughout the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with initial score of zero.
     */
    Score();

    /**
     * @brief Update the score by incrementing it.
     * 
     * This method increases the current score by one point. It can be called
     * when a scoring event occurs in the game, such as a brick being destroyed
     * or the ball going past the opponent's paddle.
     */
    void update();

    /**
     * @brief Get the current score value.
     * 
     * @return int The current score of the player.
     */
    int getValue() const;

private:
    /// Current score value
    int score_;
};

#endif // SCORE_H