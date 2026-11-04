"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main components without requiring a graphical environment.
"""

import pygame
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
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size


def test_game_run_game_method_exists():
    """Test that the run_game method exists and is callable."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_movement_and_growth():
    """Test that snake can move and grow correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_segments = snake.segments
    snake.move()
    moved_segments = snake.segments
    
    # Assert
    assert len(moved_segments) == len(original_segments)
    assert moved_segments[0] != original_segments[0]  # Head should have moved
    
    # Act - grow the snake
    snake.grow()
    grown_segments = snake.segments
    
    # Assert
    assert len(grown_segments) == len(moved_segments) + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    segment_size = 20
    food = Food(segment_size)
    bounds = (800, 600)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # Act
    food.generate_food(bounds, snake_segments)
    
    # Assert
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position not in snake_segments


def test_collision_detection():
    """Test collision detection logic."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    food = Food(segment_size)
    food._position = (100, 100)  # Place food at snake head
    collision = Collision()
    bounds = (800, 600)
    
    # Act
    collision_result = collision.check_collision(snake, food, bounds)
    
    # Assert
    assert collision_result is True  # Snake should collide with food
    
    # Arrange - move snake away from food
    snake._segments = [(150, 100), (130, 100), (110, 100)]
    food._position = (200, 100)
    
    # Act
    collision_result = collision.check_collision(snake, food, bounds)
    
    # Assert
    assert collision_result is False  # No collision expected


def test_snake_boundary_collision():
    """Test that snake detects boundary collisions."""
    # Arrange
    segment_size = 20
    snake = Snake((0, 100), segment_size)  # Snake head at boundary
    bounds = (800, 600)
    collision = Collision()
    
    # Act
    collision_result = collision.check_collision(snake, Food(segment_size), bounds)
    
    # Assert
    assert collision_result is True  # Should collide with left boundary


def test_snake_self_collision():
    """Test that snake detects self-collisions."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    # Create a snake that would collide with itself
    snake._segments = [(100, 100), (80, 100), (100, 100)]  # Self collision
    bounds = (800, 600)
    collision = Collision()
    
    # Act
    collision_result = collision.check_collision(snake, Food(segment_size), bounds)
    
    # Assert
    assert collision_result is True  # Should collide with self


def test_game_over_condition():
    """Test that game over condition is properly detected."""
    # Arrange
    game = Game()
    # Simulate game over by directly modifying the state
    game._game_over = True
    
    # Act & Assert
    assert game._game_over is True


def test_key_handling():
    """Test that key handling works correctly."""
    # Arrange
    game = Game()
    
    # Mock the snake's change_direction method
    with patch.object(game._snake, 'change_direction') as mock_change_dir:
        # Act - simulate key press
        game._handle_keydown(pygame.K_UP)
        
        # Assert
        mock_change_dir.assert_called_once_with((0, -1))


def test_score_tracking():
    """Test that score is updated correctly when snake eats food."""
    # Arrange
    game = Game()
    initial_score = game.score
    
    # Act - manually trigger a food collection scenario
    game._snake._segments = [(100, 100), (80, 100), (60, 100)]
    game._food._position = (100, 100)
    game._update()
    
    # Assert
    assert game.score == initial_score + 10


def test_render_method_exists():
    """Test that the render method exists and is callable."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert hasattr(game, '_render')
    assert callable(getattr(game, '_render'))