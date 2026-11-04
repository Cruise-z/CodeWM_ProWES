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

// Forward declarations to avoid including full headers and reduce compilation dependencies
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages game entities.
 * 
 * This class serves as the central coordinator for the Pong game, handling
 * the game lifecycle, updating game objects, and managing interactions
 * between different game components.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game instance.
   * 
   * Initializes all game components including ball, paddle, bricks,
   * collision detector, and score manager.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * Executes the game loop which handles input processing, game state updates,
   * collision detection, and rendering. This method continues running until
   * the game is explicitly stopped.
   * 
   * @return std::string A status message indicating the outcome of the game run.
   */
  std::string run();

 private:
  // Game entities
  Ball ball_;
  Paddle paddle_;
  Brick brick_;  // Single brick for simplicity, could be an array/vector in extended versions
  Collision collision_;
  Score score_;
};

#endif  // INCLUDE_GAME_H_