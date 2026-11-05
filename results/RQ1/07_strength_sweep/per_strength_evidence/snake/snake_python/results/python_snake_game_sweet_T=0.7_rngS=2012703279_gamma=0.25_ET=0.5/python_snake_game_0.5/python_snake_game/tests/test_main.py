"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Arrange
    game = Game()
    
    # Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Assert
    assert snake is not None
    assert snake.segment_size == 20
    assert snake.segments == [initial_position]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food is not None
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert food.segment_size == segment_size
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Assert
    assert collision is not None
    assert collision.grid_width == grid_width
    assert collision.grid_height == grid_height
    assert collision.segment_size == segment_size


def test_snake_movement():
    """Test that the snake can move in the correct direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Moving right by segment_size (20)
    assert snake.segments[0] == expected_position


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # New segment at tail


def test_food_generation():
    """Test that food can be generated at a valid position."""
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
    # Check that position is within grid bounds
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision
    snake_head = (40, 40)
    food_position = (40, 40)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test non-collision
    food_position = (60, 60)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test boundary collision (inside)
    snake_head = (100, 100)
    assert collision.check_boundary_collision(snake_head) is False
    
    # Test boundary collision (outside)
    snake_head = (-10, 100)
    assert collision.check_boundary_collision(snake_head) is True
    
    snake_head = (810, 100)
    assert collision.check_boundary_collision(snake_head) is True
    
    snake_head = (100, -10)
    assert collision.check_boundary_collision(snake_head) is True
    
    snake_head = (100, 610)
    assert collision.check_boundary_collision(snake_head) is True


def test_game_over_conditions():
    """Test that game over conditions are detected properly."""
    # Arrange
    game = Game()
    
    # Test boundary collision
    # Set up a snake near the boundary
    game.snake = Snake((0, 0))  # Snake at origin
    game.snake.direction = (-1, 0)  # Moving left
    game.collision = Collision(40, 30, 20)
    
    # Act
    game.update()
    
    # Assert
    assert game.game_over is True


def test_runtime_wiring():
    """Test basic runtime wiring by importing and instantiating all components."""
    # This test ensures all modules can be imported and instantiated
    # without issues, verifying basic runtime wiring
    
    # Import and instantiate all components
    game = Game()
    snake = Snake((100, 100))
    food = Food(40, 30, 20)
    collision = Collision(40, 30, 20)
    
    # Verify they're all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic functionality
    assert snake.get_head_position() == (100, 100)
    assert food.get_position() is not None
    assert collision.check_collision((0, 0), (0, 0)) is True
    assert collision.check_collision((0, 0), (1, 1)) is False