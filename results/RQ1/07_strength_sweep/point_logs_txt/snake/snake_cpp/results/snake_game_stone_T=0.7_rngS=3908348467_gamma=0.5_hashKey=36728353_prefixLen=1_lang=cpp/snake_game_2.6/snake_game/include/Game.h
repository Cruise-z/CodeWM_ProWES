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
 * The Game class manages the interaction between the snake, food,
 * map, and rules. It controls the main game loop and coordinates
 * the execution of game logic.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food,
   * map, and rules.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method starts the game and continues running until
   * the game is over. It handles the sequence of operations
   * needed for each frame of the game.
   */
  void run();

 private:
  /// The snake in the game
  Snake snake_;
  
  /// The food item in the game
  Food food_;
  
  /// The game map
  Map map_;
  
  /// The game rules engine
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_