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
 * @brief Orchestrates the overall game flow and coordinates game components.
 * 
 * The Game class manages the lifecycle of the Snake game, including initializing
 * game components, running the main game loop, and handling game state transitions.
 * It acts as the central coordinator between the Snake, Food, Map, and Rules classes.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including the snake, food, map, and rules.
   * Sets up the initial game state.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * Executes the game loop which handles user input, updates game state,
   * checks for collisions, and renders the game display.
   * The loop continues until the game ends.
   */
  void Run();

 private:
  /// @brief The snake entity in the game.
  Snake snake_;
  
  /// @brief The food item that the snake can consume.
  Food food_;
  
  /// @brief The game map that defines boundaries and drawing area.
  Map map_;
  
  /// @brief The rules engine that governs game logic and state transitions.
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_