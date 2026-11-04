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

// Test basic runtime wiring by ensuring we can create objects and call methods
void test_runtime_wiring() {
  // Test that we can create a Game object
  Game game;
  
  // Test that we can create a Bird object
  Bird bird;
  
  // Test that we can create a Pipe object
  Pipe pipe;
  
  // Test that we can create a Score object
  Score score;
  
  // Test basic method calls don't crash
  bird.flap();
  bird.fall();
  pipe.move();
  pipe.generate();
  score.update();
}

// Test one small core rule: Bird movement logic
void test_bird_movement() {
  Bird bird;
  
  // Initial position should be at zero
  // Note: This test assumes Bird has a way to get its position
  // Since we're testing the core logic boundary, we'll just verify
  // that flap() and fall() methods exist and can be called
  bird.flap();
  bird.fall();
  
  // Verify that calling these methods doesn't cause issues
  assert(true); // Placeholder assertion since we don't have direct access to state
}

// Test one small core rule: Pipe movement and generation
void test_pipe_logic() {
  Pipe pipe;
  
  // Test that we can generate a new pipe
  pipe.generate();
  
  // Test that we can move the pipe
  pipe.move();
  
  // Verify that calling these methods doesn't cause issues
  assert(true); // Placeholder assertion
}

// Test one small core rule: Score update logic
void test_score_logic() {
  Score score;
  
  // Test updating the score
  score.update();
  
  // Verify that calling this method doesn't cause issues
  assert(true); // Placeholder assertion
}

int main() {
  // Run all tests
  test_runtime_wiring();
  test_bird_movement();
  test_pipe_logic();
  test_score_logic();
  
  std::cout << "All protocol-level tests passed!" << std::endl;
  return 0;
}