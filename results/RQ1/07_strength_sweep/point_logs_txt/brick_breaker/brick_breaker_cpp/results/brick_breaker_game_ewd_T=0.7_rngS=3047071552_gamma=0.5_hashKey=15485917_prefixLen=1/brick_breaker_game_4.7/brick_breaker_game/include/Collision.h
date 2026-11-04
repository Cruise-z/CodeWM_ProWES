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

#include "Ball.h"
#include "Brick.h"
#include "Paddle.h"

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses. It encapsulates the core collision
 * detection algorithms used in the Pong game.
 */
class Collision {
 public:
    /**
     * @brief Detect collision between ball and brick
     * 
     * Determines whether the ball has collided with the given brick
     * using axis-aligned bounding box (AABB) collision detection.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision against
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Determines whether the ball has collided with the given paddle
     * using axis-aligned bounding box (AABB) collision detection.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision against
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Determines whether the ball has collided with the game boundaries
     * (left, right, top walls). Bottom wall collision is typically handled
     * by game logic rather than collision detection.
     * 
     * @param ball The ball object to check collision for
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return bool True if collision with wall occurred, false otherwise
     */
    bool detectWallCollision(const Ball& ball, double screenWidth, double screenHeight) const;
};

#endif  // INCLUDE_COLLISION_H_