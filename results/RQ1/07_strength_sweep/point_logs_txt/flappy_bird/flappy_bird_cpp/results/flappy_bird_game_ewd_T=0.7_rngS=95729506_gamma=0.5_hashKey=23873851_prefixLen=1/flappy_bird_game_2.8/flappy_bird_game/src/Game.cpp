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

void Game::run() {
  // In a full implementation, this would contain the main game loop
  // For now, we'll just ensure the components are properly initialized
  // and demonstrate their interaction
  
  // Example of how components might interact in a real game loop:
  // while (!gameOver) {
  //   bird_.flap();  // or input handling
  //   bird_.fall();
  //   pipe_.move();
  //   score_.update();
  // }
  
  // Since this is a simplified version for testing purposes,
  // we'll just verify that each component can be accessed and used
  bird_.getPosition();
  pipe_.getX();
  score_.getScore();
}