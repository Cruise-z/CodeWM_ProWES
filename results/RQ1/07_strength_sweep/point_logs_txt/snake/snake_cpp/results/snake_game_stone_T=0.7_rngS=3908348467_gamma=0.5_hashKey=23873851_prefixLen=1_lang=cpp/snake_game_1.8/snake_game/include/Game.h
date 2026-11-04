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
 * @brief Game class orchestrates the main game loop and components.
 * 
 * This class manages the lifecycle of the Snake game, coordinating
 * the snake, food, map, and rules components. It provides a run()
 * method to execute the game loop.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object.
   * 
   * Initializes all game components including snake, food, map, and rules.
   */
  Game();

  /**
   * @brief Destroy the Game object.
   * 
   * Default destructor.
   */
  ~Game() = default;

  /**
   * @brief Run the main game loop.
   * 
   * Executes the game loop which handles user input, updates game state,
   * checks collisions, and renders the game.
   */
  void run();

 private:
  // Game components
  Snake snake_;
  Food food_;
  Map map_;
  Rules rules_;
};

#endif  // INCLUDE_GAME_H_