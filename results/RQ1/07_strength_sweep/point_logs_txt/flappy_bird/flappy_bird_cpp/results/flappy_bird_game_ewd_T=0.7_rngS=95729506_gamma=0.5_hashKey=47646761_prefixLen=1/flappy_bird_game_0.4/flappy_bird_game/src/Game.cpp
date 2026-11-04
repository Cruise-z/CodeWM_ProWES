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

void Game::run() {
  // Game loop
  while (true) {
    // Update bird
    bird_.flap();
    bird_.fall();
    
    // Update pipe
    pipe_.move();
    
    // Update score
    score_.update();
    
    // Break condition - in a real implementation this would be more complex
    // For now, we'll just break after one iteration to avoid infinite loop
    break;
  }
}