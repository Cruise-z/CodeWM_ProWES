/*
 * Collision.h
 *
 * Header file for the Collision class which handles collision detection between game objects.
 * This class provides methods to detect collisions between the ball and other game elements.
 */

#ifndef COLLISION_H
#define COLLISION_H

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Class handling collision detection logic in the Pong game.
 *
 * The Collision class provides methods to detect collisions between the ball
 * and various game elements such as the paddle and bricks.
 */
class Collision {
public:
    /**
     * @brief Detect collision between the ball and the paddle.
     *
     * Checks if the ball has collided with the paddle based on their positions and dimensions.
     *
     * @param ball Reference to the Ball object
     * @param paddle Reference to the Paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between the ball and a brick.
     *
     * Checks if the ball has collided with a brick based on their positions and dimensions.
     *
     * @param ball Reference to the Ball object
     * @param brick Reference to the Brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H