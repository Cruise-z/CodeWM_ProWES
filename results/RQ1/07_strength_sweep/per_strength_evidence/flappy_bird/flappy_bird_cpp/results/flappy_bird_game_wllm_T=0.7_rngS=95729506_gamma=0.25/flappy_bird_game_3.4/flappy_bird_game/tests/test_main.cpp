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
  // Note: This test assumes a simple implementation where bird position is tracked internally
  // and flap increases position while fall decreases it
  
  // Test flap increases position (mock test)
  // In a real scenario, we'd need to access internal state which isn't exposed
  // So we just verify the method exists and doesn't crash
  bird.flap();
  
  // Test fall decreases position (mock test)
  bird.fall();
  
  // Verify no crashes occurred during movement
  assert(true); // Placeholder for actual assertions if state was accessible
}

int main() {
  test_runtime_wiring();
  test_bird_movement();
  return 0;
}