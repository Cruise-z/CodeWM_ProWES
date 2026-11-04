"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, as required by the project protocol.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated correctly."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        initial_position = [(10, 10)]
        snake = Snake(initial_position)
        
        # Test Food instantiation
        food = Food(20, 20)
        
        # Test Collision instantiation
        collision = Collision(20, 20)
        
        # Verify that the game components are properly linked
        assert game.snake is snake
        assert game.food is food
        assert game.collision is collision
        
        # Verify initial state
        assert game.score == 0
        assert not game.is_game_over
        
        print("Runtime wiring test passed")
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement functionality."""
    # Create a snake at initial position
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head has moved one step right (default direction)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head, f"Expected head at {expected_new_head}, got {snake.head}"
    
    # Check that body has shifted correctly
    expected_body = [expected_new_head, initial_head]
    assert snake.body == expected_body, f"Expected body {expected_body}, got {snake.body}"
    
    print("Core rule basic movement test passed")


def test_core_rule_growth():
    """Test a basic core rule: snake growth functionality."""
    # Create a snake at initial position
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Store initial body
    initial_body = snake.body[:]
    
    # Grow the snake
    snake.grow()
    
    # Check that snake has grown by one segment
    expected_new_body = initial_body + [initial_body[-1]]
    assert snake.body == expected_new_body, f"Expected body {expected_new_body}, got {snake.body}"
    
    print("Core rule growth test passed")


def test_core_rule_food_generation():
    """Test a basic core rule: food generation functionality."""
    # Create food with a specific grid size
    grid_width, grid_height = 10, 10
    food = Food(grid_width, grid_height)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position has changed
    assert food.position != initial_position, "Food position should have changed after generation"
    
    # Check that new position is within grid boundaries
    x, y = food.position
    assert 0 <= x < grid_width, f"Food X position {x} is outside grid width {grid_width}"
    assert 0 <= y < grid_height, f"Food Y position {y} is outside grid height {grid_height}"
    
    print("Core rule food generation test passed")


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection functionality."""
    # Create game components
    grid_width, grid_height = 10, 10
    game = Game(grid_width, grid_height)
    
    # Test wall collision (move snake to wall)
    snake = game.snake
    snake._body = [(0, 5)]  # Head at left boundary
    snake._direction = (-1, 0)  # Moving left
    
    # Check collision
    collision = game.collision
    wall_collision = collision.check_wall_collision(snake)
    assert wall_collision, "Should detect collision with left wall"
    
    # Test self collision (create a snake that collides with itself)
    snake._body = [(5, 5), (6, 5), (6, 6), (5, 6), (5, 5)]  # Self-intersecting
    snake._direction = (1, 0)  # Moving right
    self_collision = collision.check_self_collision(snake)
    assert self_collision, "Should detect self-collision"
    
    print("Core rule collision detection test passed")


def test_main_function_integration():
    """Integration test for the main function's runtime behavior."""
    # Mock sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function directly
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify result
        assert result == "success", f"Expected success, got {result}"
        
        # Verify that sys.exit was called with correct argument
        mock_exit.assert_called_once_with(0)
        
        print("Main function integration test passed")


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_basic_movement()
    test_core_rule_growth()
    test_core_rule_food_generation()
    test_core_rule_collision_detection()
    test_main_function_integration()
    print("All tests passed successfully!")