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
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with given parameters."""
    # Arrange
    initial_position = [(100, 100), (80, 100), (60, 100)]
    
    # Act
    snake = Snake(initial_position, 20)
    
    # Assert
    assert snake is not None
    assert snake.segments == initial_position
    assert snake.head == (100, 100)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized with given parameters."""
    # Arrange & Act
    food = Food(40, 30, 20)
    
    # Assert
    assert food is not None
    assert food._grid_width == 40
    assert food._grid_height == 30
    assert food._segment_size == 20
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test the basic collision detection functionality."""
    # Arrange
    rect1 = pygame.Rect(0, 0, 10, 10)
    rect2 = pygame.Rect(5, 5, 10, 10)
    rect3 = pygame.Rect(20, 20, 10, 10)
    
    # Act & Assert
    assert Collision.check_collision(rect1, rect2) is True
    assert Collision.check_collision(rect1, rect3) is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = [(100, 100), (80, 100), (60, 100)]
    snake = Snake(initial_position, 20)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = [(120, 100), (100, 100), (80, 100)]
    assert snake.segments == expected_position


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    # Arrange
    initial_position = [(100, 100), (80, 100), (60, 100)]
    snake = Snake(initial_position, 20)
    
    # Act
    snake.grow()
    
    # Assert
    expected_position = [(100, 100), (80, 100), (60, 100), (60, 100)]
    assert snake.segments == expected_position


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    food = Food(40, 30, 20)
    initial_position = food.position
    
    # Act
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert new_position != initial_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    head_rect = pygame.Rect(-1, 10, 20, 20)  # Head outside left boundary
    screen_width = 800
    screen_height = 600
    
    # Act
    result = Collision.check_boundary_collision(head_rect, screen_width, screen_height)
    
    # Assert
    assert result is True


def test_self_collision():
    """Test self collision detection."""
    # Arrange
    head_rect = pygame.Rect(100, 100, 20, 20)
    segments = [(100, 100), (80, 100), (60, 100)]  # Head collides with itself
    
    # Act
    result = Collision.check_self_collision(head_rect, segments)
    
    # Assert
    assert result is True


def test_game_run_method_exists():
    """Test that the Game class has a run_game method."""
    # Arrange
    game = Game()
    
    # Act & Assert
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))