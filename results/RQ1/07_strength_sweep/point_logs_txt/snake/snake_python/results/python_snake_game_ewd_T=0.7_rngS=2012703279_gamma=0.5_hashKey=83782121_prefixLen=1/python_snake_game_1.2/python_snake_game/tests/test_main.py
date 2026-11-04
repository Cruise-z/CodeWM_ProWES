"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main game components without
depending on the UI or Pygame-specific behavior.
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
    grid_width = 20
    grid_height = 15
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._grid_width == grid_width
    assert game._grid_height == grid_height
    assert game._segment_size == segment_size


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Act
    initial_segments = snake.segments
    snake.move()
    moved_segments = snake.segments
    
    # Assert
    assert len(initial_segments) == len(moved_segments)
    assert initial_segments[0] == (100, 100)
    assert moved_segments[0] == (120, 100)  # Head moved right by 20 pixels


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Act
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.segments[-1] == (100, 100)  # New segment at tail position


def test_food_generation():
    """Test that food is generated at a valid position."""
    # Arrange
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Act
    initial_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2


def test_collision_detection():
    """Test collision detection works correctly."""
    # Arrange
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    snake_segments = [(200, 200), (180, 200), (160, 200)]  # Head at (200, 200)
    food_position = (200, 200)
    
    # Act & Assert
    assert collision.check_collision(snake_segments, food_position) is True
    
    # Test with non-colliding positions
    food_position = (300, 300)
    assert collision.check_collision(snake_segments, food_position) is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Act & Assert
    # Inside boundaries
    assert collision.check_boundary_collision((100, 100)) is False
    
    # Outside left boundary
    assert collision.check_boundary_collision((-10, 100)) is True
    
    # Outside top boundary
    assert collision.check_boundary_collision((100, -10)) is True
    
    # Outside right boundary
    assert collision.check_boundary_collision((400, 100)) is True
    
    # Outside bottom boundary
    assert collision.check_boundary_collision((100, 300)) is True


def test_self_collision():
    """Test self collision detection."""
    # Arrange
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    snake_segments_no_collision = [(100, 100), (120, 100), (140, 100)]
    snake_segments_with_collision = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    
    # Act & Assert
    assert collision.check_self_collision(snake_segments_no_collision) is False
    assert collision.check_self_collision(snake_segments_with_collision) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game()
    
    # Mock snake and food to control behavior
    with patch.object(game, '_snake') as mock_snake, \
         patch.object(game, '_food') as mock_food, \
         patch.object(game, '_collision') as mock_collision:
        
        # Setup mock behavior for boundary collision
        mock_snake.segments = [(0, 0)]
        mock_snake.head = (0, 0)
        mock_collision.check_boundary_collision.return_value = True
        mock_collision.check_collision.return_value = False
        mock_collision.check_self_collision.return_value = False
        
        # Act
        game._update_game_state()
        
        # Assert
        assert game.game_over is True


def test_game_score_updates():
    """Test that the score increases when food is eaten."""
    # Arrange
    game = Game()
    
    # Mock snake and food to control behavior
    with patch.object(game, '_snake') as mock_snake, \
         patch.object(game, '_food') as mock_food, \
         patch.object(game, '_collision') as mock_collision:
        
        # Setup mock behavior for food collision
        mock_snake.segments = [(200, 200)]
        mock_snake.head = (200, 200)
        mock_food.position = (200, 200)
        mock_collision.check_collision.return_value = True
        mock_collision.check_boundary_collision.return_value = False
        mock_collision.check_self_collision.return_value = False
        
        # Act
        initial_score = game.score
        game._update_game_state()
        final_score = game.score
        
        # Assert
        assert final_score == initial_score + 1
        assert mock_snake.grow.called_once
        assert mock_food.generate_food.called_once


def test_direction_change_prevents_180():
    """Test that snake cannot reverse into itself."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Act
    initial_direction = snake.direction
    snake.change_direction((-1, 0))  # Try to reverse
    after_direction = snake.direction
    
    # Assert
    assert initial_direction == after_direction  # Direction should remain unchanged


def test_direction_change_allowed():
    """Test that snake can change direction to non-opposite directions."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0), segment_size=20)
    
    # Act
    initial_direction = snake.direction
    snake.change_direction((0, -1))  # Change to up
    after_direction = snake.direction
    
    # Assert
    assert initial_direction != after_direction
    assert after_direction == (0, -1)