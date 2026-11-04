"""
Test suite for the Python Snake Game protocol compliance.

This module contains tests that verify the basic runtime wiring
and one small core rule of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime wiring works correctly."""
    # Test that we can import and instantiate the main classes
    try:
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify basic instantiation
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Test basic properties
        assert hasattr(game, 'score')
        assert hasattr(game, 'game_over')
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food')
        
        # Test that snake has expected properties
        assert hasattr(snake, 'segments')
        assert hasattr(snake, 'head')
        
        # Test that food has expected properties
        assert hasattr(food, 'position')
        
        # Test that collision has expected method
        assert hasattr(Collision, 'check_collision')
        
    except Exception as e:
        raise AssertionError(f"Runtime wiring test failed: {e}")


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create a simple scenario
    snake = Snake([(5, 5)])  # Snake at position (5, 5)
    food = Food(10, 10)      # Food at position (0, 0) by default
    
    # Test case 1: Snake head at food position - should collide
    food._position = (5, 5)  # Move food to snake head position
    result = Collision.check_collision(snake, food)
    assert result is True, "Snake should collide with food when at same position"
    
    # Test case 2: Snake head not at food position - should not collide
    food._position = (0, 0)  # Move food away
    result = Collision.check_collision(snake, food)
    assert result is False, "Snake should not collide with food when at different positions"
    
    # Test case 3: Snake collides with itself (head at second segment)
    snake_self_collision = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head collides with segment
    result = Collision.check_collision(snake_self_collision, food)
    assert result is True, "Snake should collide with itself when head touches body"
    
    # Test case 4: Snake hits wall
    snake_wall = Snake([(20, 5)])  # Head at right edge of 20-width grid
    result = Collision.check_collision(snake_wall, food)
    assert result is True, "Snake should collide with wall when head goes beyond grid"
    
    # Test case 5: Snake within bounds - no collision
    snake_safe = Snake([(9, 5)])  # Head within grid bounds
    result = Collision.check_collision(snake_safe, food)
    assert result is False, "Snake should not collide when within grid bounds and not with food"
    
    # Test case 6: Snake moves to food position after initialization
    snake_move_to_food = Snake([(5, 5)])  # Snake at (5, 5)
    food._position = (5, 5)  # Food at same position
    # This should result in a collision when checked
    result = Collision.check_collision(snake_move_to_food, food)
    assert result is True, "Collision should occur when snake head equals food position"
    
    print("All collision detection tests passed")


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that all required attributes are present
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    # Check types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._score, int)
    assert isinstance(game._game_over, bool)
    
    # Check default values
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._score == 0
    assert game._game_over is False
    
    # Check that snake starts with correct segments
    expected_segments = [(5, 10), (4, 10), (3, 10)]
    assert game._snake.segments == expected_segments
    
    print("Game initialization tests passed")


def test_main_function_integration():
    """Test integration of main function with game execution."""
    # Mock the game.run_game() method to avoid pygame dependency
    with patch('python_snake_game.game.Game.run_game') as mock_run:
        mock_run.return_value = "success"
        
        # Import and test main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify result
        assert result == "success"
        
        # Verify that run_game was called
        mock_run.assert_called_once()
        
    print("Main function integration test passed")