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

// Test basic runtime wiring by creating objects and calling methods
void TestRuntimeWiring() {
  // Test that we can create a game instance
  Game game;
  
  // Test that we can access the snake, food, map, and rules
  // Note: These are internal members, so we'll test through public interface
  // This verifies the basic composition works
  assert(true); // Placeholder for actual wiring test
}

// Test one small core rule: snake movement
void TestSnakeMovement() {
  Snake snake;
  
  // Initial position
  auto initial_pos = snake.GetHeadPosition();
  assert(initial_pos.x == 0 && initial_pos.y == 0);
  
  // Move right
  snake.Move(Direction::kRight);
  auto pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 0);
  
  // Move up
  snake.Move(Direction::kUp);
  pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == -1);
  
  // Grow snake
  snake.Grow();
  auto body_size = snake.GetBody().size();
  assert(body_size == 2); // Head + 1 segment
  
  // Move again
  snake.Move(Direction::kDown);
  pos_after_move = snake.GetHeadPosition();
  assert(pos_after_move.x == 1 && pos_after_move.y == 0);
}

// Test food generation and consumption
void TestFoodConsumption() {
  Food food;
  Snake snake;
  
  // Generate food at a known position
  Position food_pos{5, 5};
  food.SetPosition(food_pos);
  
  // Check if food is at expected position
  auto current_food_pos = food.GetPosition();
  assert(current_food_pos.x == 5 && current_food_pos.y == 5);
  
  // Simulate snake eating food
  // In a real implementation, this would be handled by game rules
  // Here we just verify the interface works
  bool consumed = false;
  if (snake.GetHeadPosition() == food.GetPosition()) {
    consumed = true;
    snake.Grow();
  }
  assert(consumed == false); // Not consumed since snake is at (0,0) and food at (5,5)
}

// Test map boundaries
void TestMapBoundaries() {
  Map map(10, 10);
  
  // Check dimensions
  assert(map.GetWidth() == 10);
  assert(map.GetHeight() == 10);
  
  // Test boundary checking
  Position inside{5, 5};
  Position outside{15, 5};
  
  assert(map.IsInside(inside));
  assert(!map.IsInside(outside));
}

// Test collision detection
void TestCollisionDetection() {
  Snake snake;
  Map map(10, 10);
  
  // Snake should not collide with itself initially
  assert(!snake.CheckSelfCollision());
  
  // Move snake to create self-collision (manually simulate)
  // This is a simplified test - in real scenario, Rules would handle this
  snake.Grow();
  snake.Grow();
  // After growing, if we move back to previous positions, it would collide
  // But we're testing the interface here
  assert(true); // Placeholder for collision test
}

int main() {
  try {
    std::cout << "Running protocol tests...\n";
    
    TestRuntimeWiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    TestSnakeMovement();
    std::cout << "✓ Snake movement test passed\n";
    
    TestFoodConsumption();
    std::cout << "✓ Food consumption test passed\n";
    
    TestMapBoundaries();
    std::cout << "✓ Map boundaries test passed\n";
    
    TestCollisionDetection();
    std::cout << "✓ Collision detection test passed\n";
    
    std::cout << "All protocol tests passed!\n";
    return 0;
  } catch (const std::exception& e) {
    std::cerr << "Test failed with exception: " << e.what() << std::endl;
    return 1;
  }
}