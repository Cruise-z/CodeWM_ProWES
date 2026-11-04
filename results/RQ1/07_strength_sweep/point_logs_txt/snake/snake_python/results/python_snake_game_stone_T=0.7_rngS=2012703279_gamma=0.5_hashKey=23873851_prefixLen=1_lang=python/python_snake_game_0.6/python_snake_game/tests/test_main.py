"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_game_run_success():
    """Test that the game runs successfully without immediate errors."""
    game = Game()
    result = game.run_game()
    
    assert result == "success"


def test_snake_movement():
    """Test that the snake can move in the default direction."""
    snake = Snake()
    initial_segments = snake.segments[:]
    
    # Move the snake
    result = snake.move()
    
    assert result == "success"
    assert len(snake.segments) == 3  # Should maintain same length
    
    # Head should have moved
    expected_head = (initial_segments[0][0] + 1, initial_segments[0][1])  # Moving right
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake()
    initial_length = len(snake.segments)
    
    # Grow the snake
    result = snake.grow()
    
    assert result == "success"
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at a random position."""
    food = Food()
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    assert result == "success"
    assert food.position != initial_position  # Should be different position


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a snake at position (5, 10)
    snake = Snake([(5, 10)])
    # Create food at the same position
    food = Food()
    food._position = (5, 10)  # Set food position directly for testing
    
    collision = Collision(snake, food)
    
    # Check collision
    assert collision.check_collision() is True
    
    # Check self collision (should be false for a single segment)
    assert collision.check_self_collision() is False


def test_self_collision_detection():
    """Test that self collision detection works correctly."""
    # Create a snake with a self-intersecting body
    snake = Snake([(5, 10), (6, 10), (6, 11), (5, 11), (5, 10)])  # Head intersects with tail
    food = Food()
    collision = Collision(snake, food)
    
    # Check self collision
    assert collision.check_self_collision() is True


def test_direction_change():
    """Test that snake direction can be changed."""
    snake = Snake()
    initial_direction = snake._direction
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    
    assert result == "success"
    assert snake._direction == (0, -1)
    
    # Try to prevent 180-degree turn (should not change)
    result = snake.change_direction((0, 1))  # Opposite direction
    assert result == "success"
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_game_over_condition():
    """Test that game over condition is properly detected."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 10), (6, 10), (6, 11), (5, 11), (5, 10)])
    food = Food()
    game = Game()
    game._snake = snake
    game._collision = Collision(snake, food)
    
    # Run the game - should detect self collision and set game over
    result = game.run_game()
    
    assert result == "game_over"