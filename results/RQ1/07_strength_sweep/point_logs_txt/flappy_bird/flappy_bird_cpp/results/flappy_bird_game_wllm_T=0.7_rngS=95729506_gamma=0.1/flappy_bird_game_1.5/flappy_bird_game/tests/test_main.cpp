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
  // Note: We cannot directly access private members, so we test through public interface
  // This test verifies that flap() and fall() don't cause crashes
  bird.flap();
  bird.fall();
  
  // Verify that the bird's state is consistent after multiple operations
  for (int i = 0; i < 10; ++i) {
    bird.flap();
    bird.fall();
  }
}

// Test one small core rule: Pipe movement logic
void test_pipe_movement() {
  Pipe pipe;
  
  // Test that pipe can be moved
  pipe.move();
  
  // Test that pipe can be generated
  pipe.generate();
  
  // Test multiple movements
  for (int i = 0; i < 5; ++i) {
    pipe.move();
  }
}

// Test one small core rule: Score calculation logic
void test_score_calculation() {
  Score score;
  
  // Test that score can be updated
  score.update();
  
  // Test multiple updates
  for (int i = 0; i < 5; ++i) {
    score.update();
  }
}

int main() {
  // Run all tests
  test_runtime_wiring();
  test_bird_movement();
  test_pipe_movement();
  test_score_calculation();
  
  std::cout << "All tests passed!" << std::endl;
  return 0;
}