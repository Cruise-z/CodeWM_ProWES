"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality without relying on the graphical interface.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Moving right by segment_size (20)
    assert snake.get_head_position() == expected_position


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_all_segments()) == 2
    # The new segment should be at the tail position (same as original head)
    assert snake.get_all_segments()[-1] == initial_position


def test_food_generation():
    """Test that food is generated within valid grid bounds."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    food.generate_food()
    position = food.get_position()
    
    # Assert
    # Position should be within grid bounds
    assert 0 <= position[0] < grid_width * segment_size
    assert 0 <= position[1] < grid_height * segment_size
    # Position should be aligned to grid
    assert position[0] % segment_size == 0
    assert position[1] % segment_size == 0


def test_food_collision_detection():
    """Test collision detection between snake head and food."""
    # Arrange
    snake_head = (100, 100)
    food_position = (100, 100)
    segment_size = 20
    
    # Act
    collision = Collision.check_food_collision(snake_head, food_position, segment_size)
    
    # Assert
    assert collision is True


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    # Arrange
    snake_head = (-10, 100)  # Outside left boundary
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    collision = Collision.check_boundary_collision(snake_head, screen_width, screen_height, segment_size)
    
    # Assert
    assert collision is True


def test_self_collision_detection():
    """Test self collision detection."""
    # Arrange
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    segment_size = 20
    
    # Act
    collision = Collision.check_self_collision(segments, segment_size)
    
    # Assert
    assert collision is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Mock the snake to have a head that collides with boundary
    with patch.object(game.snake, 'get_head_position', return_value=(-10, 100)):
        # Act
        game.update_game_state()
        
        # Assert
        assert game.game_over is True


def test_score_increment():
    """Test that score increments when food is eaten."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Mock the snake to eat food
    with patch.object(game.snake, 'get_head_position', return_value=(game.food.get_position()[0], game.food.get_position()[1])):
        with patch.object(Collision, 'check_food_collision', return_value=True):
            # Act
            game.update_game_state()
            
            # Assert
            assert game.score == 10


def test_direction_change_prevents_reverse():
    """Test that snake cannot reverse direction directly."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    snake.change_direction((1, 0))  # Move right
    snake.change_direction((-1, 0))  # Try to reverse left
    
    # Assert
    # Direction should remain right, not change to left
    assert snake.direction == (1, 0)


def test_reset_functionality():
    """Test that snake resets to initial state."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Modify snake state
    snake.change_direction((0, 1))  # Move down
    snake.grow()  # Grow the snake
    
    # Act
    snake.reset(initial_position)
    
    # Assert
    assert snake.get_head_position() == initial_position
    assert snake.direction == (1, 0)  # Default direction
    assert len(snake.get_all_segments()) == 1  # Only head segment