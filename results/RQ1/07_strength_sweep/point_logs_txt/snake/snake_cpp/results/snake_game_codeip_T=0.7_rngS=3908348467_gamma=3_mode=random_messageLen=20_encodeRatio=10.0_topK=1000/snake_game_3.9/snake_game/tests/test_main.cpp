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
    
    // Check boundaries
    assert(map.get_width() == 10);
    assert(map.get_height() == 10);
    
    // Test if position is within bounds
    Position pos1{5, 5};
    assert(map.is_within_bounds(pos1) == true);
    
    Position pos2{-1, 5};
    assert(map.is_within_bounds(pos2) == false);
    
    Position pos3{5, 10};
    assert(map.is_within_bounds(pos3) == false);
}

// Test game rules: collision detection
void test_collision_detection() {
    Rules rules;
    Snake snake;
    Map map(10, 10);
    
    // Test collision with wall
    snake.set_position({9, 9}); // Near the right edge
    snake.move(Direction::RIGHT); // Should cause collision
    
    Position snake_head = snake.get_position();
    bool collides_with_wall = rules.check_collision(snake_head, map);
    assert(collides_with_wall == true);
    
    // Test collision with itself (initially should not collide)
    snake.set_position({5, 5});
    bool collides_with_self = rules.check_collision(snake_head, map);
    assert(collides_with_self == false);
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
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}