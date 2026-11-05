#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @file Collision.h
 * @brief Header file for the Collision class.
 * 
 * This file declares the Collision class which handles collision detection
 * between game entities.
 */

/**
 * @class Collision
 * @brief Static class for handling collision detection logic.
 * 
 * The Collision class provides methods to detect collisions between different
 * game entities such as the ball and paddle, or the ball and bricks.
 * It encapsulates the collision rules and responses.
 */
class Collision {
public:
    /**
     * @brief Detect collision between a ball and a paddle.
     * 
     * This method determines whether the ball and paddle are currently
     * overlapping or touching based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object to check.
     * @param paddle Reference to the Paddle object to check.
     * @return true If a collision is detected between the ball and paddle.
     * @return false If no collision is detected between the ball and paddle.
     */
    static bool detect(const Ball& ball, const Paddle& paddle);

    /**
     * @brief Detect collision between a ball and a brick.
     * 
     * This method determines whether the ball and brick are currently
     * overlapping or touching based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object to check.
     * @param brick Reference to the Brick object to check.
     * @return true If a collision is detected between the ball and brick.
     * @return false If no collision is detected between the ball and brick.
     */
    static bool detect(const Ball& ball, const Brick& brick);

private:
    // Private constructor to prevent instantiation
    Collision();
};

#endif // COLLISION_H