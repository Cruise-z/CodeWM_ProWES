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

/// @brief Game class orchestrates the main game loop and manages all game entities
class Game {
 public:
  /// @brief Default constructor initializes game components
  Game();

  /// @brief Run the main game loop
  /// @return std::string indicating game result
  std::string run();

 private:
  /// @brief Ball object representing the game ball
  Ball ball_;

  /// @brief Paddle object representing the player paddle
  Paddle paddle_;

  /// @brief Brick object representing a breakable brick
  Brick brick_;

  /// @brief Collision detector for detecting collisions between game objects
  Collision collision_;

  /// @brief Score tracker for keeping track of the player's score
  Score score_;
};

#endif  // INCLUDE_GAME_H_