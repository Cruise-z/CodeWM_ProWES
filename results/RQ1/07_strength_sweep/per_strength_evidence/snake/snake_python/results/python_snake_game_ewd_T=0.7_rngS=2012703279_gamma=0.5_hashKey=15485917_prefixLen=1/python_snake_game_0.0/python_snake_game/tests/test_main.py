"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    window_width = 800
    window_height = 600
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    game = Game(window_width, window_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.window_width == window_width
    assert game.window_height == window_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)  # Start moving right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Assert
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.segments[0] == (120, 100)  # Should have moved right by segment_size


def test_snake_growth():
    """Test that the snake can grow correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # New segment should be at tail position


def test_snake_direction_change():
    """Test that the snake can change direction correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.change_direction((0, -1))  # Change to up
    
    # Assert
    assert snake.direction == (0, -1)
    
    # Act - try to change to opposite direction (should be ignored)
    snake.change_direction((0, 1))  # Try to go down
    
    # Assert - direction should remain unchanged
    assert snake.direction == (0, -1)


def test_food_generation():
    """Test that food can be generated within grid bounds."""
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
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_collision_detection():
    """Test collision detection between snake head and food."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test case 1: Head and food at same position
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    result = collision.check_collision(snake_head, food_position)
    
    # Assert
    assert result is True
    
    # Test case 2: Head and food at different positions
    snake_head = (100, 100)
    food_position = (120, 100)
    
    # Act
    result = collision.check_collision(snake_head, food_position)
    
    # Assert
    assert result is False


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test case 1: Inside boundaries
    snake_head = (100, 100)
    
    # Act
    result = collision.check_boundary_collision(snake_head)
    
    # Assert
    assert result is False
    
    # Test case 2: Outside left boundary
    snake_head = (-10, 100)
    
    # Act
    result = collision.check_boundary_collision(snake_head)
    
    # Assert
    assert result is True
    
    # Test case 3: Outside top boundary
    snake_head = (100, -10)
    
    # Act
    result = collision.check_boundary_collision(snake_head)
    
    # Assert
    assert result is True
    
    # Test case 4: Outside right boundary
    snake_head = (800, 100)  # 40 * 20 = 800
    
    # Act
    result = collision.check_boundary_collision(snake_head)
    
    # Assert
    assert result is True
    
    # Test case 5: Outside bottom boundary
    snake_head = (100, 600)  # 30 * 20 = 600
    
    # Act
    result = collision.check_boundary_collision(snake_head)
    
    # Assert
    assert result is True


def test_snake_self_collision():
    """Test snake self collision detection."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Add some segments to make it possible to collide with itself
    snake.segments.extend([(120, 100), (140, 100)])
    
    # Act & Assert
    assert snake.check_collision_with_self() is False
    
    # Make snake collide with itself
    snake.segments[0] = (120, 100)  # Move head to where body is
    
    # Act & Assert
    assert snake.check_collision_with_self() is True


def test_game_update():
    """Test the game update logic."""
    # Arrange
    game = Game()
    
    # Act
    game.update()
    
    # Assert - should not crash and game should not be over yet
    assert game.game_over is False


def test_head_position_methods():
    """Test snake head position getter methods."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    head_pos = snake.get_head_position()
    body_positions = snake.get_body_positions()
    
    # Assert
    assert head_pos == initial_position
    assert body_positions == []


def test_empty_snake_methods():
    """Test methods on empty snake."""
    # Arrange
    snake = Snake((100, 100))
    snake.segments = []  # Make snake empty
    
    # Act & Assert
    assert snake.get_head_position() == (0, 0)
    assert snake.get_body_positions() == []
    assert snake.check_collision_with_self() is False