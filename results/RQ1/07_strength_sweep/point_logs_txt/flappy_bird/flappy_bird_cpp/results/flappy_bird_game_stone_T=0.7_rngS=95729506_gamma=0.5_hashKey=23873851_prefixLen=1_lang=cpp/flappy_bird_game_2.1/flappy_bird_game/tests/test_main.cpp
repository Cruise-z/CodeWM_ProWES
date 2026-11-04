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
  // Test that we can create a game object
  Game game;
  
  // Test that we can create a bird object
  Bird bird;
  
  // Test that we can create a pipe object
  Pipe pipe;
  
  // Test that we can create a score object
  Score score;
  
  // Verify basic functionality of each component
  // Bird should be able to flap
  bird.flap();
  
  // Pipe should be able to move
  pipe.move();
  
  // Score should be able to update
  score.update();
}

// Test one small core rule - simple scoring logic
void test_scoring_rule() {
  Score score;
  
  // Initial score should be zero
  assert(score.get_score() == 0);
  
  // After updating, score should increment
  score.update();
  assert(score.get_score() == 1);
  
  // Update again
  score.update();
  assert(score.get_score() == 2);
}

int main() {
  // Run all tests
  test_runtime_wiring();
  test_scoring_rule();
  
  std::cout << "All tests passed!" << std::endl;
  return 0;
}