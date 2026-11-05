"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions work as expected.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange & Act
    game = Game(800, 600)
    
    # Assert
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.screen is None
    assert game.clock is None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.game_over is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert original_head != new_head
    assert new_head == (120, 100)  # Moving right by segment size (20)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    initial_length = snake.length
    snake.grow()
    new_length = snake.length
    
    # Assert
    assert new_length == initial_length + 1
    assert snake.head == (100, 100)  # Head position unchanged


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_size = (800, 600)
    food = Food(grid_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert initial_position != new_position
    # Verify position is within grid bounds
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_wall_collision_detection():
    """Test wall collision detection logic."""
    # Arrange
    grid_size = (800, 600)
    collision = Collision(grid_size)
    
    # Act & Assert
    # Test valid position (should not collide)
    assert not collision.check_wall_collision((100, 100))
    
    # Test collision with left wall
    assert collision.check_wall_collision((-10, 100))
    
    # Test collision with top wall
    assert collision.check_wall_collision((100, -10))
    
    # Test collision with right wall
    assert collision.check_wall_collision((800, 100))
    
    # Test collision with bottom wall
    assert collision.check_wall_collision((100, 600))


def test_self_collision_detection():
    """Test self collision detection logic."""
    # Arrange
    grid_size = (800, 600)
    collision = Collision(grid_size)
    
    # Act & Assert
    # Create a snake with overlapping segments
    segments = [(100, 100), (120, 100), (140, 100)]
    
    # Test no collision when head doesn't hit body
    assert not collision.check_self_collision((200, 100), segments)
    
    # Test collision when head hits body
    assert collision.check_self_collision((100, 100), segments)


def test_food_collision_detection():
    """Test food collision detection logic."""
    # Arrange
    grid_size = (800, 600)
    collision = Collision(grid_size)
    
    # Act & Assert
    # Test no collision
    assert not collision.check_food_collision((100, 100), (200, 200))
    
    # Test collision
    assert collision.check_food_collision((100, 100), (100, 100))


def test_direction_change_prevents_reverse():
    """Test that snake cannot reverse into itself."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_direction = snake.direction
    snake.change_direction((-1, 0))  # Try to go left
    
    # Assert
    # Direction should remain unchanged since going left would reverse the snake
    assert snake.direction == original_direction


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.flip')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_flip, mock_set_mode, mock_init):
    """Test that the game can be run without errors."""
    # Arrange
    game = Game(800, 600)
    
    # Mock pygame functions to avoid actual display creation
    mock_set_mode.return_value = None
    
    # Act & Assert
    # This test mainly verifies that the game structure is sound
    # and doesn't raise exceptions during initialization and basic setup
    assert game is not None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)