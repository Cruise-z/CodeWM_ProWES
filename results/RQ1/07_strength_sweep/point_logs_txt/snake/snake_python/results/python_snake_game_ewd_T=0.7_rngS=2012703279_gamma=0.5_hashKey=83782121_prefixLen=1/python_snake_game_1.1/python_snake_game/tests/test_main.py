"""
Automated tests for the Python Snake Game.

This file contains protocol-compliant tests that verify the basic
runtime wiring and one small core rule of the game.
"""

import pytest
from unittest.mock import patch, MagicMock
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
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size
    assert game._initial_speed == initial_speed
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == initial_speed


def test_snake_movement():
    """Test that the Snake moves correctly."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (120, 100)  # Moved one segment size to the right
    assert snake.head == expected_position
    assert len(snake.segments) == 1  # Should still have one segment


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)
    segment_size = 20
    snake = Snake(initial_position, initial_direction, segment_size)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2  # Should now have two segments
    assert snake.segments[-1] == initial_position  # Tail should be at initial position


def test_food_generation():
    """Test that Food generates at a valid position."""
    # Arrange
    segment_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(segment_size, screen_width, screen_height)
    
    # Act
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert old_position != new_position  # Position should change
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert new_position[0] % segment_size == 0  # X coordinate should align with grid
    assert new_position[1] % segment_size == 0  # Y coordinate should align with grid
    assert 0 <= new_position[0] <= screen_width - segment_size
    assert 0 <= new_position[1] <= screen_height - segment_size


def test_collision_detection():
    """Test that Collision detects food collection correctly."""
    # Arrange
    segment_size = 20
    collision = Collision(segment_size)
    snake_segments = [(100, 100)]  # Head at (100, 100)
    food_position = (100, 100)  # Food at same position
    
    # Act
    result = collision.check_collision(snake_segments, food_position)
    
    # Assert
    assert result is True


def test_self_collision_detection():
    """Test that Collision detects self-collision correctly."""
    # Arrange
    segment_size = 20
    collision = Collision(segment_size)
    # Snake with head at (100, 100) and body segment at (100, 100) - self collision
    snake_segments = [(100, 100), (100, 100)]
    
    # Act
    result = collision.check_self_collision(snake_segments)
    
    # Assert
    assert result is True


def test_game_over_on_self_collision():
    """Test that game properly sets game_over flag on self collision."""
    # Arrange
    with patch('pygame.display.get_active', return_value=1):
        game = Game()
        # Manually set up a scenario where snake collides with itself
        game._snake = Snake((100, 100), (1, 0), 20)
        # Add a body segment at the same position as head to simulate collision
        game._snake._segments.append((100, 100))
        game._collision = Collision(20)
    
    # Act
    game._update_game_state()
    
    # Assert
    assert game._game_over is True


def test_game_quit_on_window_close():
    """Test that game returns 'quit' when window is closed."""
    # Arrange
    with patch('pygame.display.get_active', return_value=0):  # Window inactive
        game = Game()
        game._game_over = False  # Ensure game doesn't end normally
        
    # Act
    result = game.run_game()
    
    # Assert
    assert result == "quit"


def test_game_over_return():
    """Test that game returns 'game_over' when game ends due to collision."""
    # Arrange
    with patch('pygame.display.get_active', return_value=1):
        game = Game()
        game._game_over = True  # Simulate game over condition
        
    # Act
    result = game.run_game()
    
    # Assert
    assert result == "game_over"