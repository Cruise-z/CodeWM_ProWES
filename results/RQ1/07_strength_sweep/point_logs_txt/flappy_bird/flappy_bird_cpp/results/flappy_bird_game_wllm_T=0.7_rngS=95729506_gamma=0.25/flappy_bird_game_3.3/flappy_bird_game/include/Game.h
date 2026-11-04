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

#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Main game class that orchestrates the game loop and manages game entities.
 * 
 * This class coordinates between the Bird, Pipe, and Score components to create
 * a complete game experience. It handles the game lifecycle including initialization,
 * updating game state, and running the main game loop.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object.
   * 
   * Initializes all game components including the bird, pipes, and score.
   */
  Game();

  /**
   * @brief Run the main game loop.
   * 
   * This method contains the primary game loop logic which updates the game state
   * and renders the game until the game ends.
   */
  void run();

 private:
  Bird bird_;      ///< The bird entity in the game
  Pipe pipe_;      ///< The pipe entity in the game
  Score score_;    ///< The score tracking component
};

#endif  // INCLUDE_GAME_H_