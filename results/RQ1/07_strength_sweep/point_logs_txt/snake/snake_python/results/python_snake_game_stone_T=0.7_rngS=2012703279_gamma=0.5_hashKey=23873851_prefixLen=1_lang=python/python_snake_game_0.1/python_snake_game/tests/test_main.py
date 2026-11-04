"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    assert game.segment_size == 20
    assert game.fps == 10
    assert game.running is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.get_head_position() == (120, 100)  # Moving right by segment_size
    assert len(snake.get_all_segments()) == 1


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.get_all_segments()) == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert len(snake.get_all_segments()) == 2
    assert snake.get_all_segments()[-1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test that food is generated at a valid position."""
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Should be aligned to grid
    assert pos[1] % 20 == 0  # Should be aligned to grid


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Test boundary collision - inside boundary
    assert not collision.check_boundary_collision((100, 100))
    
    # Test boundary collision - outside boundary
    assert collision.check_boundary_collision((-10, 100))
    assert collision.check_boundary_collision((100, -10))
    assert collision.check_boundary_collision((400, 100))  # Beyond right edge
    assert collision.check_boundary_collision((100, 300))  # Beyond bottom edge


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Mock the clock tick method to avoid actual timing delays
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event get to return quit event immediately
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        game = Game()
        
        # This should not raise any exceptions
        result = game.run_game()
        
        # Verify the expected result
        assert result == "game_over"