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
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    cell_size = 20
    
    # Act
    game = Game(screen_width, screen_height, cell_size)
    
    # Assert
    assert game is not None
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._cell_size == cell_size
    assert game._score == 0
    assert game._game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    initial_length = 3
    
    # Act
    snake = Snake(initial_position, initial_length)
    
    # Assert
    assert snake is not None
    assert len(snake.segments) == initial_length
    assert snake.head == initial_position


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    cell_size = 20
    
    # Act
    food = Food(screen_width, screen_height, cell_size)
    
    # Assert
    assert food is not None
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_wall_detection():
    """Test wall collision detection logic."""
    # Arrange
    head_position = (-10, 100)
    screen_width = 800
    screen_height = 600
    cell_size = 20
    
    # Act
    result = Collision.check_wall_collision(
        head_position, screen_width, screen_height, cell_size
    )
    
    # Assert
    assert result is True


def test_collision_self_detection():
    """Test self collision detection logic."""
    # Arrange
    snake_head = (100, 100)
    snake_segments = [(100, 100), (120, 100), (140, 100)]
    
    # Act
    result = Collision.check_self_collision(snake_head, snake_segments)
    
    # Assert
    assert result is True


def test_collision_food_detection():
    """Test food collision detection logic."""
    # Arrange
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    result = Collision.check_food_collision(snake_head, food_position)
    
    # Assert
    assert result is True


def test_snake_movement():
    """Test snake movement logic."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position, 3)
    
    # Act
    original_segments = snake.segments.copy()
    snake.move()
    new_segments = snake.segments
    
    # Assert
    assert len(new_segments) == len(original_segments)
    assert new_segments[0] == (120, 100)  # Head should have moved right


def test_snake_growth():
    """Test snake growth logic."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position, 3)
    original_length = len(snake.segments)
    
    # Act
    snake.grow()
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == original_length + 1


def test_food_generation():
    """Test food generation logic."""
    # Arrange
    screen_width = 800
    screen_height = 600
    cell_size = 20
    food = Food(screen_width, screen_height, cell_size)
    snake_segments = [(100, 100), (120, 100), (140, 100)]
    
    # Act
    old_position = food.position
    food.generate_food(snake_segments)
    new_position = food.position
    
    # Assert
    assert old_position != new_position
    assert new_position not in snake_segments