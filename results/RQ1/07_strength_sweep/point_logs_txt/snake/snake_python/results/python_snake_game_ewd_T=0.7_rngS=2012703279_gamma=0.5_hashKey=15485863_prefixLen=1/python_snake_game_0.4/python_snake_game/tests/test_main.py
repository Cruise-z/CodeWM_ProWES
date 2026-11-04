"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default values."""
    game = Game()
    
    assert game.width == 800
    assert game.height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False
    assert game.screen is None
    assert game.clock is None


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    assert snake.segment_size == 20
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    food = Food(40, 30)
    
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized with default values."""
    collision = Collision(40, 30)
    
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake can move in the correct direction."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Move the snake
    snake.move()
    
    # Check that the head moved one segment size to the right
    expected_head = (120, 100)
    assert snake.get_head_position() == expected_head


def test_snake_growth():
    """Test that the Snake can grow when instructed."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store initial segments count
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake grew by one segment
    assert len(snake.segments) == initial_length + 1
    # Check that the new segment is at the tail position
    assert snake.segments[-1] == initial_position


def test_food_generation():
    """Test that Food can generate a new position."""
    food = Food(40, 30)
    
    # Store initial position
    old_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    new_position = food.get_position()
    
    # Positions should be different (though very unlikely to be the same)
    # We're mainly checking that the method executes without error
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_wall_collision_detection():
    """Test that Wall collision is detected correctly."""
    # Create a snake near the boundary
    snake = Snake((0, 100))  # Head at left boundary
    collision = Collision(40, 30)
    
    # Check collision with left wall
    assert collision.check_wall_collision(snake) is True
    
    # Move snake to valid position
    snake = Snake((100, 100))
    assert collision.check_wall_collision(snake) is False


def test_self_collision_detection():
    """Test that Self collision is detected correctly."""
    # Create a snake that will collide with itself
    snake = Snake((100, 100))
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Colliding segment
    
    collision = Collision(40, 30)
    assert collision.check_self_collision(snake) is True
    
    # Create a snake that won't collide
    snake = Snake((100, 100))
    snake.segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake) is False


def test_food_collision_detection():
    """Test that Food collision is detected correctly."""
    snake = Snake((100, 100))
    food = Food(40, 30)
    food.position = (100, 100)  # Place food at snake head
    
    collision = Collision(40, 30)
    assert collision.check_food_collision(snake, food) is True
    
    # Place food elsewhere
    food.position = (200, 200)
    assert collision.check_food_collision(snake, food) is False


def test_game_integration():
    """Test that core game components work together."""
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial state
    assert game.snake.get_head_position() == (
        game.grid_width // 2 * game.segment_size,
        game.grid_height // 2 * game.segment_size
    )
    
    # Verify food is generated
    assert isinstance(game.food.get_position(), tuple)
    
    # Verify no collision initially
    assert game.collision.check_wall_collision(game.snake) is False
    assert game.collision.check_self_collision(game.snake) is False
    assert game.collision.check_food_collision(game.snake, game.food) is False