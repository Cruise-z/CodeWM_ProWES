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
 * The Collision class provides methods for detecting collisions between
 * game entities and determining appropriate responses. It encapsulates
 * the core collision rules for the game.
 */
class Collision {
 public:
    /**
     * @brief Detects collision between ball and brick
     * 
     * This method checks if the ball has collided with the brick by
     * comparing their positions and dimensions.
     * 
     * @param ball The ball entity to check collision for
     * @param brick The brick entity to check collision with
     * @return bool True if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick);
};

#endif  // INCLUDE_COLLISION_H_