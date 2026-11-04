"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_segment_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange & Act
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake is not None
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake._segment_size == segment_size


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange & Act
    segment_size = 20
    food = Food(segment_size)
    
    # Assert
    assert food is not None
    assert food._segment_size == segment_size
    assert food._is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange & Act
    collision = Collision()
    
    # Assert
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move in the correct direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Moving right by segment size (20)
    assert snake.head == expected_position


def test_snake_growth():
    """Test that the Snake can grow when requested."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_length = len(snake.segments)
    snake.grow()
    
    # Assert
    assert len(snake.segments) == original_length + 1


def test_food_generation():
    """Test that Food can generate at a valid position."""
    # Arrange
    segment_size = 20
    food = Food(segment_size)
    boundaries = (800, 600)
    
    # Act
    food.generate_food(boundaries)
    
    # Assert
    assert food.is_eaten is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0


def test_collision_detection():
    """Test that Collision can detect food collision."""
    # Arrange
    segment_size = 20
    snake = Snake((40, 40), segment_size)
    food = Food(segment_size)
    food._position = (40, 40)  # Place food at same position as snake head
    food._is_eaten = False
    
    collision = Collision()
    
    # Act
    result = collision.check_food_collision(snake, food)
    
    # Assert
    assert result is True


def test_boundary_collision():
    """Test that Collision can detect boundary collision."""
    # Arrange
    segment_size = 20
    snake = Snake((0, 0), segment_size)  # Snake at boundary
    boundaries = (800, 600)
    collision = Collision()
    
    # Act
    result = collision.check_boundary_collision(snake, boundaries)
    
    # Assert
    assert result is True


def test_self_collision():
    """Test that Collision can detect self collision."""
    # Arrange
    segment_size = 20
    snake = Snake((100, 100), segment_size)
    # Make snake collide with itself by adding duplicate segment
    snake._segments.append((100, 100))
    collision = Collision()
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result is True


def test_game_run_method_exists():
    """Test that Game has a run_game method."""
    # Arrange
    game = Game()
    
    # Assert
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))