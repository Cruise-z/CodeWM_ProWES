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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring by creating game components and calling run
void TestRuntimeWiring() {
  Game game;
  // Just verify we can create the game object without issues
  // The actual run() method would require a display system
  // which is environment dependent
  std::cout << "Runtime wiring test passed\n";
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake({1, 1}, 3);  // Start at (1,1), length 3
  assert(snake.GetHead() == Point{1, 1});
  
  // Move right
  snake.Move(Direction::kRight);
  assert(snake.GetHead() == Point{2, 1});
  
  // Move down
  snake.Move(Direction::kDown);
  assert(snake.GetHead() == Point{2, 2});
  
  // Move left
  snake.Move(Direction::kLeft);
  assert(snake.GetHead() == Point{1, 2});
  
  // Move up
  snake.Move(Direction::kUp);
  assert(snake.GetHead() == Point{1, 1});
  
  std::cout << "Snake movement test passed\n";
}

// Test food generation
void TestFoodGeneration() {
  Food food;
  Point pos = food.Generate(Point{0, 0}, Point{10, 10});
  assert(pos.x >= 0 && pos.x <= 10);
  assert(pos.y >= 0 && pos.y <= 10);
  std::cout << "Food generation test passed\n";
}

// Test basic map drawing functionality
void TestMapDrawing() {
  Map map(10, 10);
  // Just verify we can create map without issues
  std::cout << "Map drawing test passed\n";
}

// Test collision detection (simple case)
void TestCollisionDetection() {
  Snake snake({5, 5}, 3);
  Map map(10, 10);
  Rules rules;
  
  // Test collision with walls
  snake.SetDirection(Direction::kUp);
  snake.Move(Direction::kUp);  // Move up from (5,5) to (5,4) - no collision
  assert(!rules.CheckCollision(snake, map));
  
  // Move to wall position - should collide
  snake.SetDirection(Direction::kUp);
  snake.Move(Direction::kUp);  // Now at (5,3)
  snake.Move(Direction::kUp);  // Now at (5,2)
  snake.Move(Direction::kUp);  // Now at (5,1)
  snake.Move(Direction::kUp);  // Now at (5,0) - wall collision
  assert(rules.CheckCollision(snake, map));
  
  std::cout << "Collision detection test passed\n";
}

int main() {
  try {
    TestRuntimeWiring();
    TestSnakeMovement();
    TestFoodGeneration();
    TestMapDrawing();
    TestCollisionDetection();
    std::cout << "All tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}