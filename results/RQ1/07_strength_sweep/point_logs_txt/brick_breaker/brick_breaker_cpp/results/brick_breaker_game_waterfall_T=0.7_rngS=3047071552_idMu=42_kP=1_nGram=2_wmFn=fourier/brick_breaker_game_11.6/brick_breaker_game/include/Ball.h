#ifndef BALL_H
#define BALL_H

/**
 * @file Ball.h
 * @brief Header file for the Ball class.
 * 
 * This file declares the Ball class which represents the ball entity
 * in the Pong game. It handles the ball's position, movement, and related properties.
 */

/**
 * @struct Position
 * @brief Simple structure to represent a 2D position.
 */
struct Position {
    float x;
    float y;
};

/**
 * @class Ball
 * @brief Represents the ball entity in the Pong game.
 * 
 * The Ball class manages the ball's position, movement, and related behaviors.
 * It provides methods to update the ball's position and retrieve its current position.
 */
class Ball {
public:
    /**
     * @brief Construct a new Ball object with default position.
     * 
     * Initializes the ball at the origin (0, 0).
     */
    Ball();

    /**
     * @brief Move the ball according to its current velocity.
     * 
     * Updates the ball's position based on its velocity. This method should be called
     * each frame to animate the ball's movement.
     */
    void move();

    /**
     * @brief Get the current position of the ball.
     * 
     * @return Position Current position of the ball.
     */
    Position getPosition() const;

private:
    /// Current position of the ball
    Position position_;
    
    /// Velocity of the ball in x and y directions
    Position velocity_;
};

#endif // BALL_H