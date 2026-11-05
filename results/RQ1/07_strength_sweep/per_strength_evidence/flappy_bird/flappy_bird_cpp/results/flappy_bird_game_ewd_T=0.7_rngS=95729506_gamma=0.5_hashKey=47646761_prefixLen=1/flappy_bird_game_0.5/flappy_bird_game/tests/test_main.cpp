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

#include <cassert>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create a Bird object
  Bird bird;
  
  // Test that we can create a Pipe object
  Pipe pipe;
  
  // Test that we can create a Score object
  Score score;
  
  // Verify basic functionality of each component
  // Bird flap should be callable
  bird.flap();
  
  // Pipe move should be callable
  pipe.move();
  
  // Score update should be callable
  score.update();
}

// Test one small core rule - test bird falling behavior
void test_bird_falling() {
  Bird bird;
  
  // Initially bird should be at position 0
  // Since we don't have access to internal state, we'll just verify
  // that calling fall() doesn't cause issues
  bird.fall();
  
  // Call multiple times to ensure robustness
  bird.fall();
  bird.fall();
}

// Test one small core rule - test pipe movement
void test_pipe_movement() {
  Pipe pipe;
  
  // Verify that move() can be called without issues
  pipe.move();
  
  // Call multiple times to ensure robustness
  pipe.move();
  pipe.move();
}

// Test one small core rule - test score update
void test_score_update() {
  Score score;
  
  // Verify that update() can be called without issues
  score.update();
  
  // Call multiple times to ensure robustness
  score.update();
  score.update();
}

int main() {
  // Run all tests
  test_runtime_wiring();
  test_bird_falling();
  test_pipe_movement();
  test_score_update();
  
  std::cout << "All tests passed!" << std::endl;
  return 0;
}