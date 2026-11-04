"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, '.')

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
    initial_speed = 10
    
    # Act
    game = Game(screen_width, screen_height, segment_size, initial_speed)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.speed == initial_speed
    assert game.running is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.head == initial_position
    assert snake.direction == (1, 0)  # Should start moving right
    assert len(snake.get_segments()) == 1
    assert snake.get_segments()[0] == initial_position


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.segment_size == segment_size
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Assert
    assert collision.screen_width == screen_width
    assert collision.screen_height == screen_height
    assert collision.segment_size == segment_size


def test_game_run_game_returns_string():
    """Test that run_game method returns a string."""
    # Arrange
    game = Game()
    
    # Mock pygame.quit to avoid actual pygame shutdown
    with patch('pygame.quit'):
        # Act & Assert
        result = game.run_game()
        assert isinstance(result, str)
        assert result in ["game_over", "quit"]


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    # Head should have moved one segment in the current direction (right)
    expected_new_head = (original_head[0] + 20, original_head[1])
    assert new_head == expected_new_head


def test_snake_growth():
    """Test that the snake grows correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    initial_length = len(snake.get_segments())
    snake.grow()
    new_length = len(snake.get_segments())
    
    # Assert
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food generates without overlapping snake."""
    # Arrange
    food = Food(40, 30, 20)
    snake = Snake((100, 100))
    
    # Act
    snake_segments = snake.get_segments()
    food.generate_food(snake_segments)
    food_position = food.get_position()
    
    # Assert
    # Food should not be at the snake's head position
    assert food_position != snake.head


def test_boundary_collision_detection():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    # Position outside the boundary
    head_position = (-10, 100)
    
    # Act
    result = collision.check_boundary_collision(head_position)
    
    # Assert
    assert result is True


def test_self_collision_detection():
    """Test self collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    # Create segments that would cause self collision
    snake_segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    
    # Act
    result = collision.check_self_collision(snake_segments)
    
    # Assert
    assert result is True


def test_food_collision_detection():
    """Test food collision detection."""
    # Arrange
    collision = Collision(800, 600, 20)
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    result = collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True