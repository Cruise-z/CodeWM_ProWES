"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    assert game is not None
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new head position
    assert snake.head == (120, 100)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Check new head position
    assert snake.head == (120, 120)


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Should have two segments now
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test food generation logic."""
    food = Food(segment_size=20)
    
    # Initially not generated
    assert food.is_generated() is False
    
    # Generate food with some snake segments
    snake_segments = [(0, 0), (20, 0), (40, 0)]
    food.generate_food((800, 600), snake_segments)
    
    # Should be generated now
    assert food.is_generated() is True
    assert food.position[0] % 20 == 0  # Position should align to segment size
    assert food.position[1] % 20 == 0  # Position should align to segment size
    assert food.position not in snake_segments  # Should not overlap with snake


def test_collision_detection():
    """Test collision detection between snake and boundaries."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    collision = Collision()
    
    # Test boundary collision (should not collide initially)
    boundaries = (800, 600)
    assert collision.check_snake_boundary_collision(snake, boundaries) is False
    
    # Move snake to boundary
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to 120, 100
    snake.move()  # Move to 140, 100
    # ... continue moving until hitting boundary
    
    # Let's simulate being at boundary
    snake._segments = [(780, 100)]  # Near right boundary
    assert collision.check_snake_boundary_collision(snake, boundaries) is False
    
    # Now put snake at actual boundary
    snake._segments = [(800, 100)]  # At right boundary
    assert collision.check_snake_boundary_collision(snake, boundaries) is True


def test_game_over_condition():
    """Test that game properly detects game over conditions."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    # Initially not game over
    assert game._game_over is False
    
    # Simulate a boundary collision
    # We'll directly manipulate the snake to be at boundary
    game._snake._segments = [(800, 300)]  # Right boundary
    
    # Update game state (this should detect collision)
    game._update_game_state()
    
    # Game should be over now
    assert game._game_over is True


def test_runtime_wiring():
    """Test basic runtime wiring by importing and creating instances."""
    # These imports and instantiations should work without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances
    game = Game()
    snake = Snake((100, 100))
    food = Food()
    collision = Collision()
    
    # Verify they're created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)