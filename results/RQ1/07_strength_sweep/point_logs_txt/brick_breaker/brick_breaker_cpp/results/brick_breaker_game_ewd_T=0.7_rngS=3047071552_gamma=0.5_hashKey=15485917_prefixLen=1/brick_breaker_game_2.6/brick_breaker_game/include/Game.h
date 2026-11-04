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
 * @brief Orchestrates the main game loop and manages game components
 * 
 * The Game class is responsible for controlling the overall flow of the game,
 * managing the interactions between game entities, and coordinating the game
 * state updates.
 */
class Game {
 private:
    Ball ball_;           ///< The game ball entity
    Paddle paddle_;       ///< The player-controlled paddle
    Brick brick_;         ///< A game brick entity
    Collision collision_; ///< Collision detection logic
    Score score_;         ///< Score tracking mechanism

 public:
    /**
     * @brief Runs the main game loop
     * 
     * This method orchestrates the game execution by repeatedly calling
     * the update methods for game components and handling game state
     * transitions until the game ends.
     * 
     * @return std::string Status message indicating successful completion
     */
    std::string run();
};

#endif  // INCLUDE_GAME_H_