"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert game is not None
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert
    assert snake is not None
    assert snake.segment_size == 20
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert food is not None
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert
    assert collision is not None
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the Snake can move in the correct direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.segments[0] == (120, 100)  # Should move right by segment_size


def test_snake_growth():
    """Test that the Snake can grow when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # New segment at tail


def test_food_generation():
    """Test that Food can generate a new position."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Store original position
    original_position = food.position
    
    # Act
    food.generate_food()
    
    # Assert
    assert food.position != original_position
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_collision_detection():
    """Test that Collision can detect collisions between snake and food."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    snake_head = (40, 40)
    food_position = (40, 40)
    
    # Act
    result = collision.check_collision(snake_head, food_position)
    
    # Assert
    assert result is True


def test_boundary_collision_detection():
    """Test that Collision can detect boundary collisions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test position inside boundary
    inside_position = (40, 40)
    result_inside = collision.check_boundary_collision(inside_position)
    
    # Test position outside boundary
    outside_position = (-10, 40)
    result_outside = collision.check_boundary_collision(outside_position)
    
    # Assert
    assert result_inside is False
    assert result_outside is True


def test_snake_self_collision():
    """Test that Snake can detect collision with itself."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Add a segment that will cause self-collision
    snake.segments.append((120, 100))
    snake.segments.append((100, 100))  # This will cause collision
    
    # Act
    result = snake.check_collision_with_self()
    
    # Assert
    assert result is True


def test_game_wiring():
    """Test basic runtime wiring by creating and running a minimal game instance."""
    # Arrange
    game = Game(window_width=400, window_height=300)
    
    # Act & Assert
    assert game.window_width == 400
    assert game.window_height == 300
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False