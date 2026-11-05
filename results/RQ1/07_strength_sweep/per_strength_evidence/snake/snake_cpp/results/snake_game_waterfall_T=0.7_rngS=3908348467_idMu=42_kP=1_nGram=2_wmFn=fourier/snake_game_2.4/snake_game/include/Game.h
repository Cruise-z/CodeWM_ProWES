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

#include <memory>
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

/**
 * @brief Game class orchestrates the main game loop and components.
 *
 * This class manages the lifecycle of the Snake game, coordinating
 * the snake, food, map, and rules components.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object.
   *
   * Initializes the game components with default settings.
   */
  Game();

  /**
   * @brief Run the main game loop.
   *
   * Executes the game loop which includes updating game state,
   * handling input, rendering, and checking for game over conditions.
   */
  void Run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;

  // Game state
  bool is_game_over_;
};

#endif  // INCLUDE_GAME_H_