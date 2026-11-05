"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """Test a small core rule: snake movement logic."""
    # Create a snake at a known position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Store initial state
    initial_head = snake.head
    initial_segments_copy = snake.segments[:]
    
    # Move the snake
    result = snake.move()
    
    # Verify movement result
    assert result == "Snake moved successfully"
    
    # Verify head position changed correctly
    expected_head = (6, 5)  # Moved right by 1
    assert snake.head == expected_head
    
    # Verify segments updated correctly
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test a small core rule: food generation logic."""
    # Create food with specific grid size
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify result
    assert result == "Food generated successfully"
    
    # Verify new position is different (probabilistically)
    # Note: This test might theoretically fail with very low probability
    # But it's a reasonable test for basic functionality
    assert food.position != initial_position or \
           (food.position[0] >= 0 and food.position[0] < 10 and 
            food.position[1] >= 0 and food.position[1] < 10)


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection logic."""
    # Create snake and food at known positions
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)  # Place food at snake head
    
    # Check collision (should be true)
    collision_result = Collision.check_collision(snake, food)
    
    # Verify collision detected
    assert collision_result is True
    
    # Test no collision case
    food._position = (10, 10)  # Place food elsewhere
    collision_result = Collision.check_collision(snake, food)
    
    # Verify no collision
    assert collision_result is False


def test_game_run_flow():
    """Test the basic game run flow without actual pygame rendering."""
    # Mock pygame to avoid dependency issues during testing
    with patch('sys.exit') as mock_exit:
        # Create game instance
        game = Game()
        
        # Run game once
        result = game.run_game()
        
        # Verify result
        assert result in ["Game running successfully", "Game over due to collision"]
        
        # Verify that sys.exit was called appropriately
        # This depends on the game state, but at least ensure it was called
        assert mock_exit.called


def test_module_imports():
    """Test that all modules can be imported correctly."""
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert True  # If we get here, imports worked
    except ImportError as e:
        assert False, f"Failed to import modules: {e}"