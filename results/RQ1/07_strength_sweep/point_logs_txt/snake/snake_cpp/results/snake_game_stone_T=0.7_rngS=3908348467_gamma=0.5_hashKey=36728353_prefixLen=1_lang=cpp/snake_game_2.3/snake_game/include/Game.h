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
 * @brief Orchestrates the overall game lifecycle.
 * 
 * The Game class manages the coordination between the snake, food,
 * map, and rules components. It controls the main game loop and
 * ensures proper sequencing of game events.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food,
   * map, and rules with default settings.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * Executes the game lifecycle, handling input, updating game state,
   * rendering, and checking for game over conditions until the game ends.
   */
  void run();

 private:
  /// The snake entity in the game
  Snake snake_;
  
  /// The food item in the game
  Food food_;
  
  /// The game map boundaries
  Map map_;
  
  /// The game rules engine
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_