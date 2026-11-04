#ifndef PADDLE_H
#define PADDLE_H

/**
 * @file Paddle.h
 * @brief Header file for the Paddle class.
 * 
 * This file declares the Paddle class which represents the paddle entity
 * in the Pong game. It handles the paddle's position, movement, and related properties.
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
 * @class Paddle
 * @brief Represents the paddle entity in the Pong game.
 * 
 * The Paddle class manages the paddle's position, movement, and related behaviors.
 * It provides methods to update the paddle's position and retrieve its current position.
 */
class Paddle {
public:
    /**
     * @brief Construct a new Paddle object with default position.
     * 
     * Initializes the paddle at the origin (0, 0).
     */
    Paddle();

    /**
     * @brief Move the paddle upward.
     * 
     * Updates the paddle's position by moving it upwards (decreasing y-coordinate).
     */
    void moveUp();

    /**
     * @brief Move the paddle downward.
     * 
     * Updates the paddle's position by moving it downwards (increasing y-coordinate).
     */
    void moveDown();

    /**
     * @brief Get the current position of the paddle.
     * 
     * @return Position Current position of the paddle.
     */
    Position getPosition() const;

private:
    /// Current position of the paddle
    Position position_;
    
    /// Height of the paddle
    static constexpr float height_ = 100.0f;
    
    /// Width of the paddle
    static constexpr float width_ = 20.0f;
};

#endif // PADDLE_H