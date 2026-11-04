"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame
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
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test that the Snake class can move correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (120, 100)  # Should move right by segment_size
    assert len(snake.segments) == 1  # Should have one segment


def test_snake_growth():
    """Test that the Snake class can grow when instructed."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    snake.grow()
    snake.move()  # Move to trigger growth
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown by one segment
    assert snake.grow_pending is False  # Growth flag should be reset


def test_food_generation():
    """Test that the Food class can generate food at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    original_position = food.position
    food.generate_food()
    
    # Assert
    assert food.position != original_position  # Should have a new position
    assert 0 <= food.position[0] < grid_width * segment_size
    assert 0 <= food.position[1] < grid_height * segment_size


def test_collision_detection():
    """Test that the Collision class can detect basic collisions."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Create a snake near the edge
    snake = Snake((0, 100), segment_size)
    
    # Create food at the same position as snake head
    food = Food(40, 30, segment_size)
    food.position = (0, 100)
    food._rect.x = 0
    food._rect.y = 100
    
    # Act & Assert
    # Test wall collision
    assert collision.check_wall_collision(snake) is True
    
    # Test self collision (snake head collides with itself - impossible here)
    assert collision.check_self_collision(snake) is False
    
    # Test food collision
    assert collision.check_food_collision(snake, food) is True


def test_game_loop_wiring():
    """Test the basic runtime wiring of the game components."""
    # Arrange
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock:
        
        # Mock the pygame objects
        mock_screen = MagicMock()
        mock_clock_instance = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_clock.return_value = mock_clock_instance
        
        # Act
        game = Game()
        
        # Assert
        assert game.screen is mock_screen
        assert game.clock is mock_clock_instance
        assert game.snake is not None
        assert game.food is not None
        assert game.collision is not None
        assert game.running is False
        assert game.score == 0