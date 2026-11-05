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

/// @brief Main game class that orchestrates the game loop and manages game entities
class Game {
 public:
  /// @brief Default constructor
  Game();

  /// @brief Run the main game loop
  /// @return Exit status of the game
  int run();

 private:
  /// @brief Ball entity in the game
  Ball ball_;

  /// @brief Paddle entity controlled by the player
  Paddle paddle_;

  /// @brief Brick entity in the game
  Brick brick_;

  /// @brief Collision detection system
  Collision collision_;

  /// @brief Score tracking system
  Score score_;
};

#endif  // INCLUDE_GAME_H_