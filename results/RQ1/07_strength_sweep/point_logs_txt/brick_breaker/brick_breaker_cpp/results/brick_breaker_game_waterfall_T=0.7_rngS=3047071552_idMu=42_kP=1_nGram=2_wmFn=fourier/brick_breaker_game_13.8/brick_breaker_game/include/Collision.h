#ifndef COLLISION_H
#define COLLISION_H

/**
 * @file Collision.h
 * @brief Header file for the Collision class that handles collision detection.
 * 
 * This file declares the Collision class which provides methods for detecting
 * collisions between game entities such as the ball and paddle, or ball and brick.
 */

/**
 * @class Collision
 * @brief Handles collision detection between game entities.
 * 
 * The Collision class provides methods to detect if two game entities
 * (like ball and paddle, or ball and brick) are colliding.
 */
class Collision {
public:
    /**
     * @brief Detect collision between a ball and a paddle.
     * 
     * Checks if the given ball and paddle are currently colliding.
     * 
     * @param ball Reference to the Ball object to check
     * @param paddle Reference to the Paddle object to check
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between a ball and a brick.
     * 
     * Checks if the given ball and brick are currently colliding.
     * 
     * @param ball Reference to the Ball object to check
     * @param brick Reference to the Brick object to check
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H