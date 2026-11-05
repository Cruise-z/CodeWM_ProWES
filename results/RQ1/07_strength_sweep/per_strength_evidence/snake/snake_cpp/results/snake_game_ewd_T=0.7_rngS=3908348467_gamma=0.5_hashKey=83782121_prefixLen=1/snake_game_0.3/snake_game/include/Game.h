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
 * @brief Main game orchestration class.
 * 
 * This class coordinates the game components including the snake, food,
 * map, and rules. It manages the game lifecycle and handles the main game loop.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game object.
   * 
   * Initializes the game components with default settings.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method starts the game and continues running until the game ends.
   * It handles the coordination between all game components.
   */
  void run();

 private:
  /// @brief The snake in the game
  Snake snake_;
  
  /// @brief The food item in the game
  Food food_;
  
  /// @brief The game map
  Map map_;
  
  /// @brief The game rules
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_