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

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses. It encapsulates the core collision
 * rules for the Pong game.
 */
class Collision {
 public:
    /**
     * @brief Construct a new Collision object
     * 
     * Initializes the collision detector with default parameters.
     */
    Collision();

    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with the given brick based on their positions
     * and dimensions. A collision is detected when the ball's bounding box intersects
     * with the brick's bounding box.
     * 
     * @param ball The ball entity to check for collision
     * @param brick The brick entity to check for collision
     * @return true If collision is detected
     * @return false If no collision is detected
     */
    bool detect(const Ball& ball, const Brick& brick) const;

 private:
    static constexpr int kCollisionThreshold_ = 10;  ///< Threshold for collision detection
};

#endif  // INCLUDE_COLLISION_H_