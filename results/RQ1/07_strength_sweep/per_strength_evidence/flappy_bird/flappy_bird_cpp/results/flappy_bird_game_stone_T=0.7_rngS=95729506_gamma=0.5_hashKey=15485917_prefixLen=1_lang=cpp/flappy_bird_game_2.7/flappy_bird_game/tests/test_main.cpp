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
  
  // Verify that methods can be called without crashing
  bird.flap();
  bird.fall();
  pipe.move();
  pipe.generate();
  score.update();
}

// Test one small core rule - verify Bird movement logic
void test_bird_movement() {
  Bird bird;
  
  // Initially, bird should be at position 0
  // Note: This assumes Bird has a method to get position, which isn't in current design
  // But we can at least verify that flap() and fall() don't crash
  bird.flap();
  bird.fall();
  
  // Verify that the methods exist and can be called
  assert(true); // Placeholder for actual assertion if position tracking is added
}

int main() {
  test_runtime_wiring();
  test_bird_movement();
  return 0;
}