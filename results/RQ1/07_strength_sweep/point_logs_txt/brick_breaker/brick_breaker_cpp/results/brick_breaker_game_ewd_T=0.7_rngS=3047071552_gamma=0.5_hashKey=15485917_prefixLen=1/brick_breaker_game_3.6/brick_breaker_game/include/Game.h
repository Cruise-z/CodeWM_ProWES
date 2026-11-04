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
 * @brief Main game class that orchestrates the game loop and manages game components
 * 
 * This class controls the overall flow of the game, including the ball movement,
 * paddle control, brick destruction, collision detection, and score updates.
 */
class Game {
 private:
    Ball ball_;           ///< The game ball object
    Paddle paddle_;       ///< The player's paddle
    Brick brick_;         ///< A brick in the game
    Collision collision_; ///< Collision detection logic
    Score score_;         ///< Current game score

 public:
    /**
     * @brief Constructs a new Game object
     * 
     * Initializes all game components with default values
     */
    Game();

    /**
     * @brief Runs the main game loop
     * 
     * This method contains the primary game loop that updates game state,
     * handles user input, detects collisions, and manages the game flow.
     * 
     * @return std::string Status message indicating successful execution
     */
    std::string run();
};

#endif  // INCLUDE_GAME_H_