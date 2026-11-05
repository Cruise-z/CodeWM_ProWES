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

#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

/**
 * @brief Runs the main game loop
 * 
 * This method orchestrates the game execution by managing
 * bird movement, pipe generation/movement, and score updates.
 */
void Game::run() {
  // In a real implementation, this would contain the main game loop
  // with timing, input handling, and rendering
  // For this simplified version, we'll just demonstrate the orchestration
  bird_.flap();
  pipe_.generate();
  pipe_.move();
  score_.update();
}