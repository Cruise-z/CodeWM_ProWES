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
 * @brief Orchestrates the overall game flow.
 * 
 * This class manages the game loop, coordinates between different
 * game components (Snake, Food, Map, Rules), and handles game state
 * transitions.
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
   * This method orchestrates the game execution by repeatedly calling
   * the update cycle which handles movement, collision detection,
   * food consumption, and rendering.
   */
  void Run();

 private:
  /// @brief The snake object representing the player's character.
  Snake snake_;
  
  /// @brief The food object that the snake can consume.
  Food food_;
  
  /// @brief The game map defining boundaries and drawing area.
  Map map_;
  
  /// @brief The rules engine managing game logic and state transitions.
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_