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
 * @brief Main game orchestration class
 * 
 * This class coordinates the game elements: Bird, Pipe, and Score
 * to create the complete Flappy Bird gameplay experience.
 */
class Game {
 public:
  /**
   * @brief Run the main game loop
   * 
   * This method orchestrates the gameplay by managing the bird's actions,
   * pipe movements, and score updates in a continuous loop until game over.
   */
  void run();

 private:
  Bird bird_;      ///< The game's bird entity
  Pipe pipe_;      ///< The game's pipe entity
  Score score_;    ///< The game's scoring system
};

#endif  // INCLUDE_GAME_H_