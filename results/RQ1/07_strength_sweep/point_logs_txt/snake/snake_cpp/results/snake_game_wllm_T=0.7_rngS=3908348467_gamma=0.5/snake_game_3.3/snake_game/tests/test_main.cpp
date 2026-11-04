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

// Test basic runtime wiring by creating a game instance and calling Run()
void TestGameRuntimeWiring() {
  try {
    Game game;
    // Just verify we can create the game object without exceptions
    // Actual run logic will be tested in other scenarios
    std::cout << "Game object created successfully\n";
  } catch (const std::exception& e) {
    std::cerr << "Error creating game: " << e.what() << std::endl;
    assert(false && "Failed to create game object");
  }
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Test initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Test movement
  snake.Move(Direction::kRight);
  auto pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 0);
  
  // Test another direction
  snake.Move(Direction::kUp);
  auto pos_after_up = snake.GetHeadPosition();
  assert(pos_after_up.x == 1 && pos_after_up.y == -1);
  
  std::cout << "Snake movement test passed\n";
}

// Test food generation and consumption
void TestFoodGenerationAndConsumption() {
  Food food;
  
  // Generate food at initial position
  Position initial_pos{0, 0};
  food.Generate(initial_pos);
  
  // Verify food was generated
  Position food_pos = food.GetPosition();
  assert(food_pos.x == 0 && food_pos.y == 0);
  
  // Consume the food
  bool consumed = food.Consume();
  assert(consumed == true);
  
  // Verify food was consumed
  Position new_pos = food.GetPosition();
  assert(new_pos.x == -1 && new_pos.y == -1); // Invalid position after consumption
  
  std::cout << "Food generation and consumption test passed\n";
}

// Test map boundaries
void TestMapBoundaries() {
  Map map(10, 10);
  
  // Test valid positions
  Position valid_pos{5, 5};
  assert(map.IsInside(valid_pos) == true);
  
  // Test invalid positions
  Position invalid_pos{15, 5};
  assert(map.IsInside(invalid_pos) == false);
  
  // Test boundary position
  Position boundary_pos{9, 9};
  assert(map.IsInside(boundary_pos) == true);
  
  std::cout << "Map boundaries test passed\n";
}

// Test basic game rules
void TestBasicGameRules() {
  Rules rules;
  
  // Test collision detection (no collision initially)
  Position snake_head{0, 0};
  Position food_pos{1, 1};
  Position obstacle_pos{2, 2};
  
  // Test no collision case
  bool collision = rules.CheckCollision(snake_head, {obstacle_pos});
  assert(collision == false);
  
  // Test food consumption (no food at head)
  bool food_consumed = rules.CheckFoodConsumption(snake_head, food_pos);
  assert(food_consumed == false);
  
  std::cout << "Basic game rules test passed\n";
}

int main() {
  try {
    std::cout << "Starting protocol-level tests...\n";
    
    TestGameRuntimeWiring();
    TestSnakeMovement();
    TestFoodGenerationAndConsumption();
    TestMapBoundaries();
    TestBasicGameRules();
    
    std::cout << "All protocol-level tests passed!\n";
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
  
  return 0;
}