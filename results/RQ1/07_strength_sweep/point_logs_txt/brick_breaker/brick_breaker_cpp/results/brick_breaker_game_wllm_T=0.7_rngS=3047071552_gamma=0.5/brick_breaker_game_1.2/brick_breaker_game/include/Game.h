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

/// @file include/Game.h
/// @brief Header file for the Game class that orchestrates the Pong game.

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

#include <string>
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/// @brief The main Game class that orchestrates the Pong game.
class Game {
 public:
  /// @brief Constructs a new Game object.
  Game();

  /// @brief Runs the main game loop.
  /// @return A string indicating the result of the game run.
  std::string run();

 private:
  /// @brief The ball in the game.
  Ball ball_;

  /// @brief The paddle in the game.
  Paddle paddle_;

  /// @brief The brick in the game.
  Brick brick_;

  /// @brief The collision detector.
  Collision collision_;

  /// @brief The score tracker.
  Score score_;
};

#endif  // INCLUDE_GAME_H_