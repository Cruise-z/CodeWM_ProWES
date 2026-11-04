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
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game by managing the bird, pipes, and score.
 * It handles the game lifecycle including initialization, updating game state,
 * and rendering (though rendering is omitted for this headless implementation).
 */
void Game::run() {
  // Initialize game components
  Bird bird;
  Pipe pipe;
  Score score;
  
  // In a real implementation, this would contain the main game loop
  // For this headless version, we'll just demonstrate the interaction
  bird.flap();
  bird.fall();
  pipe.move();
  pipe.generate();
  score.update();
  
  // Note: In a full implementation, this would continue until game over
  // and handle collision detection, scoring, etc.
}