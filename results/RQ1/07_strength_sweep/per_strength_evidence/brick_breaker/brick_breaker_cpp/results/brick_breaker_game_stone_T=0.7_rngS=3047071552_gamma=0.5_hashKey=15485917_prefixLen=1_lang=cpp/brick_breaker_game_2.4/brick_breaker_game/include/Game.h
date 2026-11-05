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
 * @brief The main Game class orchestrates the game loop and manages game components.
 * 
 * This class serves as the central coordinator for all game elements including
 * the ball, paddle, bricks, collision detection, and scoring system.
 */
class Game {
 public:
  /**
   * @brief Constructs a new Game object.
   * 
   * Initializes all game components with their default states.
   */
  Game();

  /**
   * @brief Runs the main game loop.
   * 
   * This method controls the flow of the game, calling necessary update methods
   * for each component and handling game state transitions.
   * 
   * @return std::string A status message indicating the result of the game run.
   */
  std::string run();

 private:
  // Game components
  Ball ball_;
  Paddle paddle_;
  Brick brick_;  // Single brick for testing purposes
  Collision collision_;
  Score score_;
};

#endif  // INCLUDE_GAME_H_