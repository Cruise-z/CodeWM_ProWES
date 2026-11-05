#ifndef COLLISION_H
#define COLLISION_H

/**
 * @file Collision.h
 * @brief Header file for the Collision class that handles collision detection.
 * 
 * This file declares the Collision class which provides methods for detecting
 * collisions between game entities such as the ball and paddle, or ball and bricks.
 */

/**
 * @class Collision
 * @brief Handles collision detection logic for the Pong game.
 * 
 * The Collision class provides methods to detect when two game entities
 * (like ball and paddle, or ball and brick) collide and respond appropriately.
 */
class Collision {
public:
    /**
     * @brief Construct a new Collision object.
     */
    Collision();

    /**
     * @brief Destroy the Collision object.
     */
    ~Collision() = default;

    /**
     * @brief Detect collision between ball and paddle.
     * 
     * Checks if the ball and paddle overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param paddle Reference to the Paddle object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick.
     * 
     * Checks if the ball and brick overlap based on their positions and dimensions.
     * 
     * @param ball Reference to the Ball object
     * @param brick Reference to the Brick object
     * @return bool True if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and wall boundaries.
     * 
     * Checks if the ball has hit any of the game's boundary walls.
     * 
     * @param ball Reference to the Ball object
     * @param width Width of the game area
     * @param height Height of the game area
     * @return bool True if collision with wall detected, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float width, float height) const;
};

#endif // COLLISION_H