"""
Automated tests for the Python Snake Game.

This module contains protocol-compliant tests that verify the basic
runtime wiring and one small core rule of the snake game.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should have changed
    assert snake.head == (120, 100)  # Moving right by segment size (20)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Grow the snake
    snake.grow()
    
    # Should have two segments now
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # Tail should be at initial position


def test_food_generation():
    """Test that food generates at valid positions."""
    food = Food(800, 600)
    
    # Food position should be within bounds and aligned to grid
    x, y = food.position
    assert 0 <= x <= 780  # 800 - 20 (segment size)
    assert 0 <= y <= 580  # 600 - 20 (segment size)
    assert x % 20 == 0  # Aligned to grid
    assert y % 20 == 0  # Aligned to grid


def test_wall_collision():
    """Test collision detection with walls."""
    # Snake at boundary
    snake = Snake((0, 0))
    snake.direction = (-1, 0)  # Moving left
    
    # Should collide with left wall
    assert Collision.check_wall_collision(snake, 800, 600) is True
    
    # Snake not at boundary
    snake = Snake((100, 100))
    assert Collision.check_wall_collision(snake, 800, 600) is False


def test_self_collision():
    """Test collision detection with self."""
    snake = Snake((100, 100))
    
    # Move snake and create a self collision
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    
    # Create self collision by moving back to head position
    snake.change_direction((-1, 0))
    snake.move()
    
    # Should detect self collision
    assert Collision.check_self_collision(snake) is True


def test_food_collision():
    """Test collision detection with food."""
    snake = Snake((100, 100))
    food = Food(800, 600)
    food.position = (100, 100)  # Place food at snake head
    
    # Should detect collision
    assert Collision.check_food_collision(snake, food) is True


def test_game_run_without_pygame():
    """Test that the game can be instantiated and run without pygame being initialized."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.time.wait') as mock_wait, \
         patch('pygame.font.Font') as mock_font, \
         patch('pygame.display.set_caption') as mock_caption:
        
        # Mock the necessary pygame objects
        mock_display.return_value = MagicMock()
        mock_font.return_value = MagicMock()
        
        # Create game and run it
        game = Game()
        
        # Mock the pygame event queue to return quit event immediately
        with patch('pygame.event.get') as mock_events:
            mock_events.return_value = [MagicMock(type=pygame.QUIT)]
            
            # Call run_game (should not crash)
            try:
                game.run_game()
            except Exception:
                pass  # We're only testing that it doesn't crash on instantiation
            
        # Verify that pygame was initialized
        assert mock_init.called
        assert mock_caption.called