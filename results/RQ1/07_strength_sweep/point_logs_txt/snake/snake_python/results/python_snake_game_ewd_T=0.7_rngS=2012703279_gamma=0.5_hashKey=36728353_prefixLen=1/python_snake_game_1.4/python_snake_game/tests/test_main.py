"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that game components are properly initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_core_rule_basic_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position, segment_size=20)
    
    # Verify initial state
    assert snake.get_length() == 1
    assert snake.get_position() == initial_position
    
    # Move the snake
    snake.move()
    
    # Verify movement (should move right by default)
    expected_position = (120, 100)
    assert snake.get_position() == expected_position
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert snake.get_length() == 2
    
    # Move again
    snake.move()
    
    # Verify second move
    expected_position = (140, 100)
    assert snake.get_position() == expected_position


def test_core_rule_food_generation():
    """Test food generation and collision detection."""
    # Create game components
    grid_size = (800, 600)
    segment_size = 20
    food = Food(grid_size=grid_size, segment_size=segment_size)
    
    # Verify initial food position
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Test that food can be generated at a different position
    snake_segments = [(100, 100), (80, 100)]
    food.generate_food(snake_segments)
    
    # Verify food position is not overlapping with snake
    food_pos = food.get_position()
    assert food_pos not in snake_segments


def test_core_rule_collision_detection():
    """Test collision detection logic."""
    # Create game components
    grid_size = (800, 600)
    segment_size = 20
    collision = Collision(grid_size=grid_size, segment_size=segment_size)
    
    # Test wall collision - inside bounds
    head_pos = (100, 100)
    assert not collision.check_wall_collision(head_pos)
    
    # Test wall collision - outside bounds
    head_pos = (-10, 100)
    assert collision.check_wall_collision(head_pos)
    
    head_pos = (810, 100)
    assert collision.check_wall_collision(head_pos)
    
    head_pos = (100, -10)
    assert collision.check_wall_collision(head_pos)
    
    head_pos = (100, 610)
    assert collision.check_wall_collision(head_pos)
    
    # Test self collision
    segments = [(100, 100), (80, 100), (60, 100)]
    head_pos = (100, 100)  # Head collides with body
    assert collision.check_self_collision(head_pos, segments)
    
    segments = [(100, 100), (80, 100), (60, 100)]
    head_pos = (120, 100)  # No collision
    assert not collision.check_self_collision(head_pos, segments)
    
    # Test food collision
    head_pos = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(head_pos, food_pos)
    
    head_pos = (100, 100)
    food_pos = (120, 100)
    assert not collision.check_food_collision(head_pos, food_pos)


def test_game_integration():
    """Test integration of core game components."""
    # Mock pygame to avoid initialization issues in tests
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.time.set_timer'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.get_surface') as mock_display_surface, \
         patch('pygame.display.flip'):
        
        # Mock event handling
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # Mock display surface
        mock_surface = MagicMock()
        mock_display_surface.return_value = mock_surface
        
        # Create a game instance
        game = Game(screen_size=(800, 600), segment_size=20)
        
        # Verify initialization
        assert game is not None
        assert game.get_score() == 0
        assert not game.is_game_over()
        
        # Test that we can access all required components
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Test that snake starts correctly
        snake_pos = game._snake.get_position()
        expected_start_pos = (400, 300)  # Center of 800x600 grid with 20px segments
        assert snake_pos == expected_start_pos