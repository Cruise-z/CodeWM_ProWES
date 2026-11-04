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

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Main game class that orchestrates the game loop and manages
 *        interactions between game entities.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game object.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This function initializes the game state and continues running
   * until the game is over. It handles updating all game entities
   * and checking for collisions.
   */
  void run();

 private:
  /** @brief The game ball */
  Ball ball_;

  /** @brief The player paddle */
  Paddle paddle_;

  /** @brief The bricks in the game */
  Brick brick_;

  /** @brief Collision detection and response handler */
  Collision collision_;

  /** @brief Score tracking object */
  Score score_;
};

#endif  // INCLUDE_GAME_H_