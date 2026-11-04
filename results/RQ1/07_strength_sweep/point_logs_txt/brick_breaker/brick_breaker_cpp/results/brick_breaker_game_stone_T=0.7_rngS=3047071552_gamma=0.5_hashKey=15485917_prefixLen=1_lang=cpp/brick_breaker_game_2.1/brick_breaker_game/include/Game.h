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
 * @brief Game class orchestrates the main game loop and manages game components.
 * 
 * This class serves as the central controller for the Pong game, coordinating
 * the behavior of the ball, paddle, bricks, collision detection, and scoring.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object.
   * 
   * Initializes all game components with default values.
   */
  Game();

  /**
   * @brief Destroy the Game object.
   * 
   * Cleans up any resources managed by the game instance.
   */
  ~Game();

  /**
   * @brief Run the main game loop.
   * 
   * Executes the primary game loop which handles updates, rendering, and
   * game state management until the game ends.
   * 
   * @return std::string A status message indicating the result of the game run.
   */
  std::string run();

 private:
  // Game components
  Ball* ball_;         ///< Pointer to the game ball
  Paddle* paddle_;     ///< Pointer to the player paddle
  Brick* brick_;       ///< Pointer to a game brick
  Collision* collision_; ///< Pointer to the collision detection system
  Score* score_;       ///< Pointer to the score tracking system
};

#endif  // INCLUDE_GAME_H_