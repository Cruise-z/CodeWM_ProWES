"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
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
    """Test that the Food class initializes correctly."""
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
    # Position should be within grid bounds
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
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


def test_snake_move():
    """Test that the Snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = (120, 100)  # Moving right by segment_size (20)
    assert snake.get_head_position() == expected_head
    assert len(snake.get_all_segments()) == 1


def test_snake_grow():
    """Test that the Snake grows correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    initial_segments = snake.get_all_segments().copy()
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.get_all_segments()) == 2
    # Tail should be at the same position as the original head
    assert snake.get_all_segments()[-1] == initial_position


def test_food_generation():
    """Test that Food generates a new position."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    old_position = food.get_position()
    
    # Act
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert old_position != new_position
    # New position should be within grid bounds
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_food():
    """Test food collision detection."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create snake at food position
    snake = Snake((20, 20), segment_size)
    food = Food(grid_width, grid_height, segment_size)
    food.position = (20, 20)  # Place food at same position as snake head
    
    # Act
    result = collision.check_food_collision(snake, food)
    
    # Assert
    assert result is True


def test_collision_wall():
    """Test wall collision detection."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create snake at wall position
    snake = Snake((-20, 100), segment_size)  # Head at left wall
    
    # Act
    result = collision.check_wall_collision(snake)
    
    # Assert
    assert result is True


def test_collision_self():
    """Test self collision detection."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create snake that will collide with itself
    snake = Snake((100, 100), segment_size)
    snake.segments = [(100, 100), (120, 100), (100, 100)]  # Self collision
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result is True


def test_game_run_initialization():
    """Test that game can be initialized without errors."""
    # Arrange & Act
    with patch('pygame.display.set_mode') as mock_set_mode:
        with patch('pygame.time.Clock') as mock_clock:
            game = Game()
            
            # Assert
            assert game is not None
            assert mock_set_mode.called
            assert mock_clock.called


def test_game_state_management():
    """Test basic game state management."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False