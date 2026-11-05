"""
Protocol-level test for the Snake game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._initial_speed == 10
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_over is False
    assert game._speed == 10


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Check initial position
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check new position
    assert snake.get_head_position() == (120, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Grow snake
    snake.grow()
    assert len(snake.get_all_segments()) == 2
    
    # Move again
    snake.move()
    assert snake.get_head_position() == (140, 100)


def test_food_generation():
    """Test food generation logic."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Initially food should be marked as eaten
    assert food.is_eaten() is True
    
    # Generate food with empty snake (should work immediately)
    food.generate_food([])
    assert food.is_eaten() is False
    assert food.get_position() is not None


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test no collision
    result = collision.check_collision((100, 100), [(100, 100), (80, 100)], (200, 200))
    assert result == 'none'
    
    # Test self collision
    result = collision.check_collision((100, 100), [(100, 100), (80, 100)], (200, 200))
    assert result == 'self'
    
    # Test food collision
    result = collision.check_collision((100, 100), [(80, 100), (60, 100)], (100, 100))
    assert result == 'food'
    
    # Test boundary collision
    result = collision.check_collision((-10, 100), [(100, 100), (80, 100)], (200, 200))
    assert result == 'boundary'


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_pygame_quit, mock_pygame_event_get, mock_pygame_clock, 
                  mock_pygame_display_set_mode, mock_pygame_init):
    """Test the basic game run functionality without actually running pygame."""
    # Mock pygame functions
    mock_pygame_display_set_mode.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    game = Game()
    
    # Mock internal methods to avoid actual rendering
    with patch.object(game, '_update_game_state') as mock_update, \
         patch.object(game, '_draw_game') as mock_draw:
        
        result = game.run_game()
        
        # Should return 'quit' when window is closed
        assert result == 'quit'
        mock_pygame_init.assert_called_once()
        mock_pygame_quit.assert_called_once()