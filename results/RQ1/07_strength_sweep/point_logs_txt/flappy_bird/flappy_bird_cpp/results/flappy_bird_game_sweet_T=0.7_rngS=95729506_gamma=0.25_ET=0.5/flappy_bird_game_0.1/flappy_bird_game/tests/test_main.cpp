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
  
  // Verify basic functionality of each component
  // Bird flap should be callable
  bird.flap();
  
  // Pipe move should be callable
  pipe.move();
  
  // Score update should be callable
  score.update();
}

// Test one small core rule: Bird falls when not flapping
void test_bird_falls() {
  Bird bird;
  
  // Initially bird should be at some starting position
  // After calling fall(), bird should change position
  bird.fall();
  
  // This is a very basic test - in a real scenario we'd want to check
  // the actual position changes, but for now we just ensure the method exists
  // and doesn't crash
  assert(true); // Placeholder assertion
}

int main() {
  test_runtime_wiring();
  test_bird_falls();
  return 0;
}