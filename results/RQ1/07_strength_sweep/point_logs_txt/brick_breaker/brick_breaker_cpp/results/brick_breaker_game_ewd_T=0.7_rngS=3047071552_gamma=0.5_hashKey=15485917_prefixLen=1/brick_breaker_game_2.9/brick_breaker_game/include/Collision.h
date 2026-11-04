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
#include "Brick.h"
#include "Paddle.h"

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses.
 */
class Collision {
 public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision handler with default settings.
     */
    Collision();

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with the given brick.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick);

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the given paddle.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle);

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the game boundaries (walls).
     * 
     * @param ball The ball object to check collision for
     * @param screenWidth Width of the game screen
     * @param screenHeight Height of the game screen
     * @return bool True if collision with wall occurred, false otherwise
     */
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight);

    /**
     * @brief Handle collision response
     * 
     * Updates the ball's velocity based on the type of collision that occurred.
     * 
     * @param ball The ball object to update velocity for
     * @param brick The brick that was hit (optional)
     * @param paddle The paddle that was hit (optional)
     * @return std::string Status message indicating the result of the collision response
     */
    std::string handleCollision(Ball& ball, const Brick* brick = nullptr, const Paddle* paddle = nullptr);

 private:
    // No private members needed for current implementation
};

#endif  // INCLUDE_COLLISION_H_