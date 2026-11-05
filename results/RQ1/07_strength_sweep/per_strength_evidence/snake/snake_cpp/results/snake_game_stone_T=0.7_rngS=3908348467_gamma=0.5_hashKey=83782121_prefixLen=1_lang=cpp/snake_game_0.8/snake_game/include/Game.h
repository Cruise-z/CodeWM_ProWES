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

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

/**
 * @brief Orchestrates the overall game flow and coordinates game components.
 * 
 * The Game class manages the lifecycle of the snake game, including
 * initializing game components, running the main game loop, and handling
 * game state transitions based on rules.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method orchestrates the game execution by:
   * 1. Updating the snake's position
   * 2. Checking for collisions
   * 3. Checking for food consumption
   * 4. Generating new food if needed
   * 5. Drawing the updated game state
   * 6. Updating game state based on rules
   * 
   * The loop continues until a game over condition is met.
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