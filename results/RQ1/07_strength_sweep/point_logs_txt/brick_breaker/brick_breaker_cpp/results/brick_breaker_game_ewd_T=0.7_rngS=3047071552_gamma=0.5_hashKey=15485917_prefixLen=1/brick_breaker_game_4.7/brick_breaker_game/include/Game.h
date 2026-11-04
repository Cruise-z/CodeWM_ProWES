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
 * @brief Main game class orchestrating the game loop and interactions
 * 
 * This class manages the overall game state, including the ball, paddle,
 * bricks, collision detection, and scoring system. It controls the game
 * loop and coordinates interactions between game components.
 */
class Game {
 private:
    Ball ball_;           ///< The game ball object
    Paddle paddle_;       ///< The player's paddle
    Brick brick_;         ///< A sample brick for testing
    Collision collision_; ///< Collision detection logic
    Score score_;         ///< Score tracking system

 public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components with their default states.
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the primary game loop which handles updates, rendering,
     * and input processing until the game ends.
     * 
     * @return std::string Exit status message
     */
    std::string run();
};

#endif  // INCLUDE_GAME_H_