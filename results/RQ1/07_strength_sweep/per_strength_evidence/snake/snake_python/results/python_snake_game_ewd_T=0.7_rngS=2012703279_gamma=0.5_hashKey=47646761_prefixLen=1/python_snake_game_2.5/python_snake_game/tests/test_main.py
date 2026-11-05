"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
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
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized with initial positions."""
    # Arrange
    initial_position = [(10, 7), (9, 7), (8, 7)]
    
    # Act
    snake = Snake(initial_position)
    
    # Assert
    assert snake is not None
    assert snake.head == (10, 7)
    assert snake.segments == initial_position


def test_food_initialization():
    """Test that the Food class can be initialized with grid dimensions."""
    # Arrange
    grid_width = 20
    grid_height = 15
    
    # Act
    food = Food(grid_width, grid_height)
    
    # Assert
    assert food is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < grid_width
    assert 0 <= food.position[1] < grid_height


def test_collision_wall_detection():
    """Test wall collision detection with a snake near boundary."""
    # Arrange
    grid_width = 10
    grid_height = 10
    initial_position = [(0, 5)]  # Snake head at left boundary
    snake = Snake(initial_position)
    collision = Collision()
    
    # Act & Assert
    assert collision.check_wall_collision(snake, grid_width, grid_height) is True
    
    # Test with snake inside boundaries
    inside_position = [(5, 5)]
    snake_inside = Snake(inside_position)
    assert collision.check_wall_collision(snake_inside, grid_width, grid_height) is False


def test_collision_self_detection():
    """Test self collision detection when snake bites itself."""
    # Arrange
    initial_position = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5)]
    snake = Snake(initial_position)
    collision = Collision()
    
    # Act & Assert
    # Snake head collides with segment at index 1 (which is at (4, 5))
    assert collision.check_self_collision(snake) is True
    
    # Test with no self collision
    normal_position = [(5, 5), (4, 5), (3, 5)]
    normal_snake = Snake(normal_position)
    assert collision.check_self_collision(normal_snake) is False


def test_collision_food_detection():
    """Test food collision detection when snake eats food."""
    # Arrange
    snake_position = [(5, 5)]
    food_position = (5, 5)
    snake = Snake(snake_position)
    food = Food(10, 10)
    food._position = food_position  # Set food position directly
    collision = Collision()
    
    # Act & Assert
    assert collision.check_food_collision(snake, food) is True
    
    # Test with no collision
    food_position = (10, 10)
    food._position = food_position
    assert collision.check_food_collision(snake, food) is False


def test_game_loop_integration():
    """Test basic integration of game components in a minimal game loop."""
    # Arrange
    game = Game()
    
    # Act - simulate one update cycle
    game._update()
    
    # Assert
    # Score should remain zero since no food was consumed
    assert game.score == 0
    # Game should not be over initially
    assert game.game_over is False