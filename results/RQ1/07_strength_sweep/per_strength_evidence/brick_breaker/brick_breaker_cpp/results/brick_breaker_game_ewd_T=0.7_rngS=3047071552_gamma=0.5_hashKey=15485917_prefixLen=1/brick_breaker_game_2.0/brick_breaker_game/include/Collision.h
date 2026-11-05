/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include <string>
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses. It encapsulates the core collision
 * detection rules for the Pong game.
 */
class Collision {
 public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision detection system with default parameters.
     */
    Collision();

    /**
     * @brief Destroy the Collision object
     * 
     * Cleans up any resources held by the collision system.
     */
    ~Collision() = default;

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle based on their
     * current positions and dimensions.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision with
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick based on their
     * current positions and dimensions.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision with
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls).
     * 
     * @param ball The ball object to check collision for
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return bool True if collision with wall is detected, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float window_width, float window_height) const;

 private:
    static constexpr float kDefaultEpsilon = 0.001f;  ///< Small epsilon value for floating-point comparisons
};

#endif  // INCLUDE_COLLISION_H_