#include <cassert>
#include <iostream>
#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    // This test ensures the basic components can be instantiated and linked
    try {
        Game game;
        // If we get here without exception, wiring is good
        assert(true);
    } catch (...) {
        assert(false && "Runtime wiring failed");
    }
}

// Test one small core rule: snake movement
void test_snake_movement() {
    Snake snake;
    
    // Initial position should be at (0, 0)
    auto initial_pos = snake.get_position();
    assert(initial_pos.x == 0 && initial_pos.y == 0);
    
    // Move right
    snake.move(Direction::RIGHT);
    auto pos_after_move = snake.get_position();
    assert(pos_after_move.x == 1 && pos_after_move.y == 0);
    
    // Move up
    snake.move(Direction::UP);
    pos_after_move = snake.get_position();
    assert(pos_after_move.x == 1 && pos_after_move.y == 1);
    
    // Grow the snake
    snake.grow();
    assert(snake.get_length() == 2);
    
    // Move again
    snake.move(Direction::LEFT);
    pos_after_move = snake.get_position();
    assert(pos_after_move.x == 0 && pos_after_move.y == 1);
}

// Test food generation and consumption
void test_food_generation_and_consumption() {
    Food food;
    
    // Generate food at random position
    auto food_pos = food.generate();
    assert(food_pos.x >= 0 && food_pos.y >= 0);
    
    // Consume the food
    bool consumed = food.consume();
    assert(consumed == true);
    
    // Try to consume when no food exists
    bool consumed_again = food.consume();
    assert(consumed_again == false);
}

// Test map boundaries
void test_map_boundaries() {
    Map map(10, 10);
    
    // Check valid positions
    Position pos1{5, 5};
    assert(map.is_valid_position(pos1) == true);
    
    // Check invalid positions
    Position pos2{-1, 5};
    assert(map.is_valid_position(pos2) == false);
    
    Position pos3{15, 5};
    assert(map.is_valid_position(pos3) == false);
    
    Position pos4{5, -1};
    assert(map.is_valid_position(pos4) == false);
    
    Position pos5{5, 15};
    assert(map.is_valid_position(pos5) == false);
}

// Test game rules for collision
void test_collision_detection() {
    Rules rules;
    Snake snake;
    Map map(10, 10);
    
    // Test collision with wall
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP);
    snake.move(Direction::UP); // Now at (0, 9) - near top wall
    
    Position head_pos = snake.get_position();
    bool collision = rules.check_collision(head_pos, map);
    assert(collision == false); // Should not collide yet
    
    // Move up again to hit wall
    snake.move(Direction::UP);
    head_pos = snake.get_position();
    collision = rules.check_collision(head_pos, map);
    assert(collision == true); // Should collide with wall now
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed\n";
        
        test_snake_movement();
        std::cout << "✓ Snake movement test passed\n";
        
        test_food_generation_and_consumption();
        std::cout << "✓ Food generation and consumption test passed\n";
        
        test_map_boundaries();
        std::cout << "✓ Map boundaries test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}