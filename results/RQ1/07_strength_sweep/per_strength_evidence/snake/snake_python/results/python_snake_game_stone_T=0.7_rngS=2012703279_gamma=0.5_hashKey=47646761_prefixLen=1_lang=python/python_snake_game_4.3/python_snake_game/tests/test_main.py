"""
Automated test suite for the Python Snake Game.

This module contains tests for the core game functionality,
ensuring proper runtime wiring and basic rule enforcement.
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
    
    assert game._board_width == 800
    assert game._board_height == 600
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._running is False
    assert hasattr(game, '_clock')
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((100, 100))
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    assert snake.head == (110, 100)
    assert len(snake.segments) == 1
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    
    assert snake.head == (110, 110)
    assert len(snake.segments) == 1


def test_snake_growing():
    """Test that the snake grows when instructed."""
    snake = Snake((100, 100))
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Should have grown
    assert len(snake.segments) == 2
    assert snake.head == (110, 100)


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(800, 600)
    
    # Position should be within board bounds (10x10 grid cells)
    pos = food.position
    assert 0 <= pos[0] <= 790  # 800 - 10
    assert 0 <= pos[1] <= 590  # 600 - 10
    assert pos[0] % 10 == 0
    assert pos[1] % 10 == 0


def test_collision_detection():
    """Test basic collision detection logic."""
    collision = Collision(800, 600)
    
    # Boundary collision test
    assert collision.check_boundary_collision((-10, 100)) is True
    assert collision.check_boundary_collision((810, 100)) is True
    assert collision.check_boundary_collision((100, -10)) is True
    assert collision.check_boundary_collision((100, 610)) is True
    assert collision.check_boundary_collision((100, 100)) is False
    
    # Self collision test
    segments = [(100, 100), (110, 100), (120, 100)]
    assert collision.check_self_collision((100, 100), segments) is True
    assert collision.check_self_collision((150, 100), segments) is False
    
    # Food collision test
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    assert collision.check_food_collision((100, 100), (110, 100)) is False


def test_game_loop_integration():
    """Test that the game integration works correctly with basic logic."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock_class, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mock objects
        mock_clock = MagicMock()
        mock_clock_class.return_value = mock_clock
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Create game instance
        game = Game()
        
        # Mock the internal methods that depend on pygame
        with patch.object(game, '_update_game_state'), \
             patch.object(game, '_render'):
            
            # Run game once
            result = game.run_game()
            
            # Verify expected behavior
            assert "Game over!" in result
            assert "Final score:" in result