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

#include <string>

// Forward declarations to avoid including heavy headers
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game class that orchestrates the game loop and interactions
 * between game entities.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object
   */
  Game();

  /**
   * @brief Destroy the Game object
   */
  ~Game();

  /**
   * @brief Run the main game loop
   * 
   * @return std::string Status message of the game execution
   */
  std::string run();

 private:
  // Game entities
  Ball* ball_;
  Paddle* paddle_;
  Brick* brick_;
  
  // Game rules
  Collision* collision_;
  Score* score_;
};

#endif  // INCLUDE_GAME_H_