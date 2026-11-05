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
 * @brief Orchestrates the Flappy Bird game logic
 * 
 * This class manages the interaction between the bird, pipes, and score
 * to create the complete game experience.
 */
class Game {
 public:
  /**
   * @brief Runs the main game loop
   * 
   * This method orchestrates the game flow by updating the bird's position,
   * moving pipes, checking collisions, and updating the score.
   */
  void run();

 private:
  Bird bird_;      ///< The bird entity in the game
  Pipe pipe_;      ///< The pipe entity in the game
  Score score_;    ///< The score tracking mechanism
};

#endif  // INCLUDE_GAME_H_