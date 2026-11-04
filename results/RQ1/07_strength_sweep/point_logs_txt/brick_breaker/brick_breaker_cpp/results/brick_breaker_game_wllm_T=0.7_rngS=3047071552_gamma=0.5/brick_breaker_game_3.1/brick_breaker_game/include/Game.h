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
 * @brief Main game class that orchestrates the game loop and manages game entities.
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
   * This method controls the game flow, including updating game entities,
   * handling collisions, and managing the score.
   */
  void run();

 private:
  Ball ball_;           /**< The game ball entity. */
  Paddle paddle_;       /**< The player paddle entity. */
  Brick brick_;         /**< A brick entity for testing. */
  Collision collision_; /**< Collision detection handler. */
  Score score_;         /**< Score tracking manager. */
};

#endif  // INCLUDE_GAME_H_