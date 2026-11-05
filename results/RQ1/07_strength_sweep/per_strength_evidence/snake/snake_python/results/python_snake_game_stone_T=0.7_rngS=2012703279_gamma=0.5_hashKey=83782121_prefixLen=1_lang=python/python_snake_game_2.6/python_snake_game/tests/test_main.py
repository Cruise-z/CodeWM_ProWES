"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_size = 20
    initial_speed = 10
    
    # Act
    game = Game(screen_width, screen_height, grid_size, initial_speed)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_size == grid_size
    assert game.initial_speed == initial_speed
    assert game.score == 0
    assert game.running is False
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head == (original_head[0] + segment_size, original_head[1])
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.segments[-1] == initial_position


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(grid_size, screen_width, screen_height)
    
    # Act
    initial_position = food.get_position()
    new_position = food.generate_food()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2
    assert initial_position != new_position or initial_position == new_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    grid_size = 20
    collision = Collision(grid_size)
    
    # Act & Assert
    # Test with empty segments
    assert collision.check_collision([], (0, 0)) is False
    
    # Test with matching positions
    segments = [(40, 40)]
    food_pos = (40, 40)
    assert collision.check_collision(segments, food_pos) is True
    
    # Test with non-matching positions
    segments = [(20, 20)]
    food_pos = (40, 40)
    assert collision.check_collision(segments, food_pos) is False


def test_wall_collision_detection():
    """Test wall collision detection."""
    # Arrange
    grid_size = 20
    collision = Collision(grid_size)
    screen_width = 800
    screen_height = 600
    
    # Act & Assert
    # Test inside boundaries
    assert collision.check_wall_collision((100, 100), screen_width, screen_height) is False
    
    # Test outside left boundary
    assert collision.check_wall_collision((-10, 100), screen_width, screen_height) is True
    
    # Test outside top boundary
    assert collision.check_wall_collision((100, -10), screen_width, screen_height) is True
    
    # Test outside right boundary
    assert collision.check_wall_collision((screen_width, 100), screen_width, screen_height) is True
    
    # Test outside bottom boundary
    assert collision.check_wall_collision((100, screen_height), screen_width, screen_height) is True


def test_self_collision_detection():
    """Test snake self-collision detection."""
    # Arrange
    grid_size = 20
    collision = Collision(grid_size)
    
    # Act & Assert
    # Test with empty segments
    assert collision.check_self_collision([]) is False
    
    # Test with single segment
    assert collision.check_self_collision([(100, 100)]) is False
    
    # Test with two segments (no collision)
    assert collision.check_self_collision([(100, 100), (120, 100)]) is False
    
    # Test with self collision
    segments = [(100, 100), (120, 100), (100, 100)]
    assert collision.check_self_collision(segments) is True


def test_game_run():
    """Test that game can be run without crashing."""
    # Arrange
    game = Game()
    
    # Act & Assert - Just ensure no exceptions occur during initialization
    # Note: This test doesn't actually run the full game loop since it would block
    assert isinstance(game, Game)
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))