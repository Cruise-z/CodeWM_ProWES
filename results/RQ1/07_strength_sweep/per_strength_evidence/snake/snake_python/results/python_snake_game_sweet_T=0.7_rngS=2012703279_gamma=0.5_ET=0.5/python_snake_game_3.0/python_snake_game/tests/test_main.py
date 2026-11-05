"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated correctly."""
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    
    # Verify that the snake and food have the expected attributes
    assert hasattr(snake, '_segments')
    assert hasattr(food, '_position')
    
    # Verify that the game's snake and food are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection between snake and food."""
    # Create a snake at position (5, 5) and food at (5, 5)
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)  # Set food position to match snake head
    
    # Check if collision occurs (should be True)
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is True
    
    # Change food position to (6, 5) 
    food._position = (6, 5)
    
    # Check if collision occurs (should be False)
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is False
    
    # Test collision with self (snake head at (5, 5) with body at (4, 5))
    snake = Snake([(5, 5), (4, 5)])
    food._position = (6, 5)  # Different position to avoid food collision
    
    # Check if self collision occurs (should be True)
    collision_result = Collision.check_self_collision(snake)
    assert collision_result is True
    
    # Test collision with boundaries
    snake = Snake([(0, 5)])  # Head at boundary
    food._position = (6, 5)  # Different position to avoid food collision
    
    # Check if boundary collision occurs (should be True)
    collision_result = Collision.check_bounds_collision(snake, 20, 15)
    assert collision_result is True


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that the game has the expected components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game._game_over is False
    
    # Check that the snake starts with the correct initial position
    expected_initial_segments = [(5, 10), (4, 10), (3, 10)]
    assert game.snake.segments == expected_initial_segments
    
    # Check that the food is generated at a valid position
    food_pos = game.food.position
    assert 0 <= food_pos[0] < 20  # grid_width
    assert 0 <= food_pos[1] < 15  # grid_height


def test_game_run():
    """Test that the game can be run without exceptions."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    # The result should be a string
    assert isinstance(result, str)
    
    # The result should contain expected keywords
    assert "Game" in result or "game" in result.lower()


def test_game_reset():
    """Test that the game can be reset correctly."""
    game = Game()
    
    # Move the snake to change its state
    game.snake.move((1, 0))
    
    # Reset the game
    result = game.reset()
    
    # The result should be a success message
    assert result == "Game reset successfully"
    
    # After reset, the game should not be over
    assert game._game_over is False
    
    # The snake should be reset to its initial position
    expected_initial_segments = [(5, 10), (4, 10), (3, 10)]
    assert game.snake.segments == expected_initial_segments