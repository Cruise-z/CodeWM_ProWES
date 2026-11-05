#ifndef BALL_H
#define BALL_H

#include <utility>

/**
 * @file Ball.h
 * @brief Header file for the Ball class.
 * 
 * This file declares the Ball class which represents the ball entity in the game.
 * It handles the ball's position and movement logic.
 */

/**
 * @class Ball
 * @brief Represents the ball entity in the game.
 * 
 * The Ball class manages the ball's position and provides methods for moving
 * the ball within the game space.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object at the origin (0, 0).
     */
    Ball();

    /**
     * @brief Move the ball one step in its current direction.
     * 
     * This method updates the ball's position based on its current velocity.
     * The actual movement logic should be implemented in the source file.
     */
    void move();

    /**
     * @brief Get the current position of the ball.
     * 
     * @return std::pair<int, int> The x and y coordinates of the ball's position.
     */
    std::pair<int, int> getPosition() const;

private:
    // Private member variables to store the ball's position
    std::pair<int, int> position_;
    
    // Private member variables to store the ball's velocity
    std::pair<int, int> velocity_;
};

#endif // BALL_H