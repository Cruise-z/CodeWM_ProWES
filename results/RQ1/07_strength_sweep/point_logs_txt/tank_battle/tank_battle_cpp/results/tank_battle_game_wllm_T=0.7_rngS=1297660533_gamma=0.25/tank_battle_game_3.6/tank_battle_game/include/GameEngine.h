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

#ifndef INCLUDE_GAMEENGINE_H_
#define INCLUDE_GAMEENGINE_H_

#include "Tank.h"
#include "Projectile.h"
#include "Score.h"

/**
 * @brief Main game engine class that orchestrates the game loop and
 *        manages game entities and scoring.
 */
class GameEngine {
 public:
  /**
   * @brief Construct a new GameEngine object.
   */
  GameEngine();

  /**
   * @brief Run the main game loop.
   * 
   * This method handles the game lifecycle including tank movement,
   * firing projectiles, updating projectile positions, checking collisions,
   * and updating the score.
   */
  void run();

 private:
  Tank tank_;           /**< The player's tank entity */
  Projectile projectile_; /**< The current projectile entity */
  Score score_;         /**< The scoring system */
};

#endif  // INCLUDE_GAMEENGINE_H_