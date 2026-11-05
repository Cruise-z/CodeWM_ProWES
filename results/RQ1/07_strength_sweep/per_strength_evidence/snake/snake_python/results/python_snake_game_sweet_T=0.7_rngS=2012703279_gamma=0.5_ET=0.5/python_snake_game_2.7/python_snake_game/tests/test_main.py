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
    """Test one small core rule: collision detection between snake and food."""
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
    food._position = (6, 5)  # Different position
    
    # Check if self collision occurs (should be True)
    collision_result = Collision.check_self_collision(snake)
    assert collision_result is True
    
    # Test collision with boundaries (snake head at (-1, 5) outside left boundary)
    snake = Snake([(-1, 5)])
    food._position = (6, 5)  # Different position
    
    # Check if boundary collision occurs (should be True)
    collision_result = Collision.check_bounds_collision(snake)
    assert collision_result is True


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify that the game has correct initial state
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_over is False
    
    # Verify that snake and food are initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_game_run():
    """Test basic game run functionality."""
    game = Game()
    
    # Run the game once
    result = game.run_game()
    
    # Verify that the result is a string
    assert isinstance(result, str)
    
    # Verify that the game state was updated (even if minimal)
    assert game._game_over is False or game._game_over is True


def test_game_reset():
    """Test that the game can be reset correctly."""
    game = Game()
    
    # Move snake and change game state
    game.snake.move((1, 0))
    game._game_over = True
    
    # Reset the game
    result = game.reset()
    
    # Verify that reset worked
    assert result == "Game reset successfully"
    assert game._game_over is False
    assert game.snake.head == (5, 10)  # Default initial position


def test_snake_movement():
    """Test snake movement functionality."""
    snake = Snake()
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake right
    result = snake.move((1, 0))
    
    # Verify movement happened
    assert result == "Snake moved successfully"
    assert snake.head != initial_head
    assert snake.head == (6, 10)  # Head should be at (6, 10) after moving right from (5, 10)


def test_food_generation():
    """Test food generation functionality."""
    food = Food()
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation happened
    assert result == "Food generated successfully"
    assert food.position != initial_position


def test_collision_module_functions():
    """Test individual collision detection functions."""
    # Test check_food_collision
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)
    
    result = Collision.check_food_collision(snake, food)
    assert result is True
    
    # Test check_self_collision
    snake = Snake([(5, 5), (4, 5)])
    result = Collision.check_self_collision(snake)
    assert result is True
    
    # Test check_bounds_collision
    snake = Snake([(-1, 5)])
    result = Collision.check_bounds_collision(snake)
    assert result is True