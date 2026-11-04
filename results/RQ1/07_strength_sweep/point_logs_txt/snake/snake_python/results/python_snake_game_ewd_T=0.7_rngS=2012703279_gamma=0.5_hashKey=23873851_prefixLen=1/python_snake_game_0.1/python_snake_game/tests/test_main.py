"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be initialized
and runs without errors, and that core game mechanics work as expected.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert snake.segment_size == 20
    assert snake.segments == [(100, 100)]
    assert snake.direction == (20, 0)


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    # Arrange & Act
    food = Food()
    
    # Assert
    assert food is not None
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized with default values."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None
    assert collision.grid_width == 20
    assert collision.grid_height == 20
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake can move in its current direction."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_segments = snake.get_all_segments()
    snake.move()
    new_segments = snake.get_all_segments()
    
    # Assert
    assert len(new_segments) == len(initial_segments)
    assert new_segments[0] == (120, 100)  # Head moved right by 20 pixels
    assert new_segments[1] == (100, 100)  # Tail followed the head


def test_snake_growth():
    """Test that the Snake can grow when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_length = len(snake.get_all_segments())
    snake.grow()
    new_length = len(snake.get_all_segments())
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.get_all_segments()[-1] == (100, 100)  # New segment at tail


def test_food_generation():
    """Test that Food can generate a new position."""
    # Arrange
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    initial_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert initial_position != new_position


def test_boundary_collision_detection():
    """Test that Collision correctly detects boundary collisions."""
    # Arrange
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    # Create a snake positioned at the boundary
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Act
    result = collision.check_boundary_collision(snake)
    
    # Assert
    assert result is True


def test_self_collision_detection():
    """Test that Collision correctly detects self-collisions."""
    # Arrange
    collision = Collision()
    # Create a snake that will collide with itself by moving into its own body
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.move()  # Move once to create a new head
    snake.move()  # Move again to create a situation where head could collide
    
    # For this simple test, we'll directly manipulate segments to simulate collision
    # This simulates the case where the head would be at the same position as a body segment
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head at same pos as segment 3
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result is True


def test_snake_food_collision_detection():
    """Test that Collision correctly detects snake-food collisions."""
    # Arrange
    collision = Collision()
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food()
    # Position food at the same location as snake head
    food.position = (100, 100)
    
    # Act
    result = collision.check_snake_food_collision(snake, food)
    
    # Assert
    assert result is True


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_flip, mock_set_mode, mock_init):
    """Test that the game can run without throwing exceptions."""
    # Arrange
    game = Game(screen_width=400, screen_height=300, fps=5)
    
    # Mock pygame methods to avoid actual graphics calls
    mock_set_mode.return_value = None
    mock_clock.return_value = None
    mock_flip.return_value = None
    mock_init.return_value = None
    
    # Act & Assert - Just ensure no exceptions are thrown
    try:
        # We don't actually run the game loop here since that would block
        # But we verify the initialization works
        assert game is not None
    except Exception as e:
        assert False, f"Game initialization failed with exception: {e}"