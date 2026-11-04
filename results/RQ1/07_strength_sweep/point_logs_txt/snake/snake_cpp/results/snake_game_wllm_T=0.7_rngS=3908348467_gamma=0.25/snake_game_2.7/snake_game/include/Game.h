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

// Forward declarations for dependency injection
class Snake;
class Food;
class Map;
class Rules;

/**
 * @brief Main game orchestrator class
 * 
 * This class coordinates all game components including:
 * - Snake movement and growth
 * - Food generation and consumption
 * - Game map rendering
 * - Game rules enforcement
 * 
 * The game follows a simple loop:
 * 1. Update snake position
 * 2. Check for collisions
 * 3. Check for food consumption
 * 4. Generate new food if needed
 * 5. Update game state
 * 6. Draw the game state
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object
   * 
   * Initializes all game components with default parameters.
   * The game map is initialized with standard dimensions.
   */
  Game();

  /**
   * @brief Run the main game loop
   * 
   * This method contains the primary game execution logic.
   * It runs until the game state indicates the game should end.
   * The game loop handles updating game state, checking conditions,
   * and rendering the current frame.
   */
  void run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;

  // Game state tracking
  bool game_over_;
};

#endif  // INCLUDE_GAME_H_