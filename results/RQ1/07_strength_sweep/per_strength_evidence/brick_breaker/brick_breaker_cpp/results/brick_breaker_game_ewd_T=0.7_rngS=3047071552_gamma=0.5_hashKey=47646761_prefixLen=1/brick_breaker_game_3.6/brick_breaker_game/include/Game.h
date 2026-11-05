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

// Forward declarations to avoid including full headers where possible
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game class that orchestrates the game lifecycle and interactions
 * 
 * This class manages the core game loop and coordinates the behavior of
 * game entities like Ball, Paddle, Brick, Collision detection, and Score tracking.
 */
class Game {
 private:
  Ball* ball_;           ///< Pointer to the game ball
  Paddle* paddle_;       ///< Pointer to the player paddle
  Brick* brick_;         ///< Pointer to a brick (for testing purposes)
  Collision* collision_; ///< Pointer to collision detector
  Score* score_;         ///< Pointer to score manager

 public:
  /**
   * @brief Construct a new Game object
   * 
   * Initializes all game components with default values
   */
  Game();

  /**
   * @brief Destroy the Game object
   * 
   * Cleans up dynamically allocated memory for game components
   */
  ~Game();

  /**
   * @brief Run the main game loop
   * 
   * Executes the primary game logic including movement, collision detection,
   * and score updates until the game ends
   * 
   * @return std::string Status message indicating game result
   */
  std::string run();
};

#endif  // INCLUDE_GAME_H_