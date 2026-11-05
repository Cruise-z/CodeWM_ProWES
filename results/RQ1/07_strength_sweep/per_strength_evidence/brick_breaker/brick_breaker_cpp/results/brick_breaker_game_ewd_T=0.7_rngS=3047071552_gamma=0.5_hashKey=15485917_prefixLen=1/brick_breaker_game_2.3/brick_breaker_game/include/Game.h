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

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include <string>
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Main game class that orchestrates the game loop and manages game entities
 * 
 * This class controls the overall game flow, including the initialization, 
 * updating of game objects, and handling of game events like collisions and scoring.
 */
class Game {
 public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components including ball, paddle, bricks, 
     * collision detector, and score tracker.
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the primary game loop which handles updates, collision detection,
     * and rendering until the game ends.
     * 
     * @return std::string Status message indicating the result of the game run
     */
    std::string run();

 private:
    Ball ball_;           ///< The game ball entity
    Paddle paddle_;       ///< The player-controlled paddle
    Brick brick_;         ///< A sample brick for testing
    Collision collision_; ///< Collision detection logic
    Score score_;         ///< Score tracking system
};

#endif  // INCLUDE_GAME_H_