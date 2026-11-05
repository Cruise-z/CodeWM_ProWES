"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import Mock, patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core modules can be imported successfully."""
    # This test ensures that the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake(initial_position=(100, 100))
    assert snake is not None
    assert snake.get_head_position() == (100, 100)
    assert snake.get_all_segments() == [(100, 100)]
    assert snake._direction == (1, 0)


def test_snake_movement():
    """Test that Snake can move in different directions."""
    snake = Snake(initial_position=(100, 100))
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    segments = snake.get_all_segments()
    assert segments[0] == (120, 100)  # Should have moved by segment_size (20)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    segments = snake.get_all_segments()
    assert segments[0] == (120, 120)  # Should have moved by segment_size (20)


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    snake = Snake(initial_position=(100, 100))
    
    # Grow the snake
    snake.grow()
    segments = snake.get_all_segments()
    assert len(segments) == 2
    assert segments[1] == (100, 100)  # Tail should be at original head position
    
    # Grow again
    snake.grow()
    segments = snake.get_all_segments()
    assert len(segments) == 3
    assert segments[2] == (100, 100)  # New tail should be at previous tail position


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    food = Food(grid_width=40, grid_height=30)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # Generate food that doesn't collide with snake
    food.generate_food(snake_segments)
    position = food.get_position()
    
    # Verify food was placed
    assert position is not None
    assert not food.is_eaten()
    
    # Mark as eaten
    food.set_eaten()
    assert food.is_eaten()


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(grid_width=40, grid_height=30)
    
    # Test boundary collision (outside bounds)
    head_position = (-10, 100)  # Outside left boundary
    assert collision.check_collision_with_boundaries(head_position)
    
    head_position = (810, 100)  # Outside right boundary (800px screen)
    assert collision.check_collision_with_boundaries(head_position)
    
    head_position = (100, -10)  # Outside top boundary
    assert collision.check_collision_with_boundaries(head_position)
    
    head_position = (100, 610)  # Outside bottom boundary (600px screen)
    assert collision.check_collision_with_boundaries(head_position)
    
    # Test boundary collision (inside bounds)
    head_position = (100, 100)  # Inside bounds
    assert not collision.check_collision_with_boundaries(head_position)


def test_game_initialization():
    """Test that Game can be initialized successfully."""
    game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20


def test_headless_game_run():
    """Test that Game can run without graphics (headless mode)."""
    # Mock pygame to avoid actual rendering
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.display.quit'), \
         patch('pygame.quit'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_set_mode.return_value = Mock()
        mock_clock_instance = Mock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = [Mock(type=pygame.QUIT)]
        
        # Create game instance
        game = Game(screen_width=800, screen_height=600, grid_width=40, grid_height=30)
        
        # Try to run the game (should quit immediately due to mocked events)
        result = game.run_game()
        
        # Verify the result
        assert result == "game_over" or result == "quit"
        
        # Verify that pygame was called properly
        mock_set_mode.assert_called_once()
        mock_clock_instance.tick.assert_called()