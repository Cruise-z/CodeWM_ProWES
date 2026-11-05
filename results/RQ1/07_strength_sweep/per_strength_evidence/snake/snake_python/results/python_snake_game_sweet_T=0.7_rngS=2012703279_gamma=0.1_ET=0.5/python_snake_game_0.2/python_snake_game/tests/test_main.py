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
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False
    assert game.screen is None
    assert game.clock is None


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert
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
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the Snake can move correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.segments[0] == (120, 100)  # Should have moved right
    assert len(snake.segments) == 1  # Length should remain the same


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown by one segment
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
    assert food.position != original_position  # Position should have changed


def test_collision_detection():
    """Test that Collision can detect collisions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test snake-food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    
    # Act
    collision_result = collision.check_collision(snake_head, food_position)
    
    # Assert
    assert collision_result is True
    
    # Test boundary collision
    boundary_position = (-10, 40)
    
    # Act
    boundary_collision = collision.check_boundary_collision(boundary_position)
    
    # Assert
    assert boundary_collision is True


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating and running a simple game instance."""
    # Arrange
    game = Game(window_width=400, window_height=300, grid_width=20, grid_height=15)
    
    # Act & Assert - Just verify we can create the instance without errors
    assert isinstance(game, Game)
    assert game.window_width == 400
    assert game.window_height == 300
    assert game.grid_width == 20
    assert game.grid_height == 15


def test_core_rule_snake_self_collision():
    """Test the core rule: snake collides with itself."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Add some segments to make a simple self-collision scenario
    snake.segments.extend([(120, 100), (140, 100), (160, 100)])
    
    # Move snake to collide with itself
    snake.direction = (1, 0)  # Moving right
    snake.move()  # Head moves to (180, 100)
    
    # Act
    collision_result = snake.check_collision_with_self()
    
    # Assert
    assert collision_result is False  # No collision yet
    
    # Now move again to cause collision
    snake.move()  # Head moves to (200, 100)
    
    # Act
    collision_result = snake.check_collision_with_self()
    
    # Assert
    assert collision_result is False  # Still no collision
    
    # Manually set a collision condition
    snake.segments[0] = (140, 100)  # Head moves to where body segment is
    
    # Act
    collision_result = snake.check_collision_with_self()
    
    # Assert
    assert collision_result is True