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
 * @brief Game orchestrates the main game loop and coordinates all game components.
 * 
 * The Game class is responsible for initializing all game components,
 * running the main game loop, and handling game state transitions.
 * It acts as the central coordinator between the Snake, Food, Map, and Rules classes.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game object.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method contains the primary game loop that continues until the game ends.
   * It handles user input, updates game state, and renders the game.
   */
  void run();

 private:
  /// @brief The snake in the game
  Snake snake_;
  
  /// @brief The food in the game
  Food food_;
  
  /// @brief The game map
  Map map_;
  
  /// @brief The game rules
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_