#ifndef COLLISION_H
#define COLLISION_H

/**
 * @file Collision.h
 * @brief Header file for the Collision class.
 * 
 * This file declares the Collision class which handles collision detection
 * between game entities such as the ball and paddles or bricks.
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
 * @brief Forward declaration of Ball class.
 */
class Ball;

/**
 * @class Paddle
 * @brief Forward declaration of Paddle class.
 */
class Paddle;

/**
 * @class Brick
 * @brief Forward declaration of Brick class.
 */
class Brick;

/**
 * @class Collision
 * @brief Static class handling collision detection logic.
 * 
 * The Collision class provides static methods to detect collisions between
 * game entities. It encapsulates the collision rules and responses.
 */
class Collision {
public:
    /**
     * @brief Detect collision between a ball and a paddle.
     * 
     * Checks if the ball and paddle overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param paddle Reference to the Paddle object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    static bool detect(const Ball& ball, const Paddle& paddle);

    /**
     * @brief Detect collision between a ball and a brick.
     * 
     * Checks if the ball and brick overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param brick Reference to the Brick object
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    static bool detect(const Ball& ball, const Brick& brick);

private:
    // Private constructor to prevent instantiation
    Collision() = delete;
};

#endif // COLLISION_H