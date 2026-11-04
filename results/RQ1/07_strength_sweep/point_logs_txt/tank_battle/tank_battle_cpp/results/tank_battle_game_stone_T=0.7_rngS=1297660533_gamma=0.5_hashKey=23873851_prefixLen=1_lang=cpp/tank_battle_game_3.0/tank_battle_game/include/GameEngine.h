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
 * @brief Orchestrates the main game loop and coordinates game entities.
 */
class GameEngine {
 public:
  /**
   * @brief Constructs a new GameEngine instance.
   */
  GameEngine();

  /**
   * @brief Runs the main game loop.
   * 
   * This method orchestrates the game lifecycle, including tank movement,
   * projectile firing, projectile movement, and collision detection.
   */
  void run();

 private:
  Tank tank_;
  Projectile projectile_;
  Score score_;
};

#endif  // INCLUDE_GAMEENGINE_H_