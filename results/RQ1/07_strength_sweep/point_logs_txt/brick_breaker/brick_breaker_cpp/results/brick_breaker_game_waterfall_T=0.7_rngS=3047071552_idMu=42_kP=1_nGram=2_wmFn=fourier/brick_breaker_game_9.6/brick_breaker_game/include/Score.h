#ifndef SCORE_H
#define SCORE_H

/**
 * @file Score.h
 * @brief Header file for the Score class.
 * 
 * This file declares the Score class which manages the player's score in the game.
 * It provides methods for updating and retrieving the current score.
 */

/**
 * @class Score
 * @brief Manages the player's score in the game.
 * 
 * The Score class keeps track of the current score and provides methods to
 * increment and retrieve the score value. It encapsulates the scoring logic
 * and ensures consistent score management throughout the game.
 */
class Score {
public:
    /**
     * @brief Construct a new Score object with an initial score of zero.
     */
    Score();

    /**
     * @brief Update the score by incrementing it by one.
     * 
     * This method increases the current score by one point. It should be called
     * when the player successfully scores points (e.g., when the ball hits a brick).
     */
    void update();

    /**
     * @brief Get the current score value.
     * 
     * @return int The current score of the player.
     */
    int getValue() const;

private:
    // Private member variable to store the current score
    int score_;
};

#endif // SCORE_H