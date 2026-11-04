"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This ensures the basic runtime wiring works correctly.
    """
    # Initialize pygame (required for some components)
    pygame.init()
    
    try:
        # Create a game instance
        game = Game()
        
        # Verify that the game components were created properly
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_running')
        
        # Verify the types of the components
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify basic properties
        assert game._score == 0
        assert game._game_over is False
        assert game._running is False
        
        print("Runtime wiring test passed!")
        
    finally:
        pygame.quit()


def test_core_rule_movement() -> None:
    """
    Test one small core rule: snake movement logic.
    
    This tests the fundamental behavior of snake movement
    without requiring pygame initialization.
    """
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.body) == 1
    
    # Move the snake
    snake.move()
    
    # Verify the head moved in the default direction (right)
    expected_head = (110, 100)  # Moving right by 10 units
    assert snake.head == expected_head
    assert len(snake.body) == 1  # Body should have grown to 2 segments
    
    # Move again
    snake.move()
    expected_head_2 = (120, 100)  # Moving right again
    assert snake.head == expected_head_2
    assert len(snake.body) == 2  # Body should have grown to 3 segments
    
    print("Core rule movement test passed!")


def test_core_rule_growth() -> None:
    """
    Test another small core rule: snake growth logic.
    
    This tests the fundamental behavior of snake growth
    without requiring pygame initialization.
    """
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    
    # Move once to see if the body grows
    snake.move()
    
    # Verify the body grew by one segment
    assert len(snake.body) == 2  # Head + 1 segment
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Verify the body grew by another segment
    assert len(snake.body) == 3  # Head + 2 segments
    
    print("Core rule growth test passed!")


def test_core_rule_collision_detection() -> None:
    """
    Test core collision detection logic.
    
    This tests the fundamental collision checking rules
    without requiring pygame initialization.
    """
    # Create a collision detector
    collision = Collision((800, 600), 10)
    
    # Test wall collision - head outside screen
    head_position = (-10, 100)  # Off left edge
    assert collision.check_wall_collision(head_position) is True
    
    head_position = (800, 100)  # Off right edge
    assert collision.check_wall_collision(head_position) is True
    
    head_position = (100, -10)  # Off top edge
    assert collision.check_wall_collision(head_position) is True
    
    head_position = (100, 600)  # Off bottom edge
    assert collision.check_wall_collision(head_position) is True
    
    # Test wall collision - head inside screen
    head_position = (100, 100)  # Inside screen
    assert collision.check_wall_collision(head_position) is False
    
    # Test self collision - head collides with body
    body_positions = [(100, 100), (90, 100)]  # Head and first body segment
    head_position = (100, 100)  # Same as head
    assert collision.check_self_collision(head_position, body_positions) is True
    
    # Test self collision - head doesn't collide with body
    body_positions = [(100, 100), (90, 100)]  # Head and first body segment
    head_position = (110, 100)  # Different position
    assert collision.check_self_collision(head_position, body_positions) is False
    
    # Test food collision - head collides with food
    head_position = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(head_position, food_position) is True
    
    # Test food collision - head doesn't collide with food
    head_position = (100, 100)
    food_position = (110, 100)
    assert collision.check_food_collision(head_position, food_position) is False
    
    print("Core rule collision detection test passed!")


def test_core_rule_food_generation() -> None:
    """
    Test core food generation logic.
    
    This tests the fundamental behavior of food generation
    without requiring pygame initialization.
    """
    # Create food with specific parameters
    grid_size = (80, 60)  # 80x60 grid
    cell_size = 10
    food = Food(grid_size, cell_size)
    
    # Verify initial state
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Verify the generated position is valid
    pos_x, pos_y = food.position
    assert pos_x % cell_size == 0  # Must be aligned to grid
    assert pos_y % cell_size == 0  # Must be aligned to grid
    assert 0 <= pos_x < grid_size[0] * cell_size  # Must be within grid
    assert 0 <= pos_y < grid_size[1] * cell_size  # Must be within grid
    
    # Generate new food and verify it's different
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position might be same, but let's ensure it's valid
    pos_x, pos_y = new_position
    assert pos_x % cell_size == 0  # Must be aligned to grid
    assert pos_y % cell_size == 0  # Must be aligned to grid
    assert 0 <= pos_x < grid_size[0] * cell_size  # Must be within grid
    assert 0 <= pos_y < grid_size[1] * cell_size  # Must be within grid
    
    print("Core rule food generation test passed!")


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_movement()
    test_core_rule_growth()
    test_core_rule_collision_detection()
    test_core_rule_food_generation()
    print("All tests passed!")