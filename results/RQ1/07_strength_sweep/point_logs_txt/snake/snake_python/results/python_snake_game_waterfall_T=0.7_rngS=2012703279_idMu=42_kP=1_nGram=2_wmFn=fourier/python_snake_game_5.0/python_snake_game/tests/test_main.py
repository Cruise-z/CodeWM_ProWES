"""
Automated test suite for the Snake Game protocol and core rules.

This module contains tests for the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main modules can be imported and instantiated
    without issues, verifying the basic runtime setup.
    """
    # Test that we can import and instantiate the main components
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that we can create a Game instance
    game = Game()
    assert game is not None
    assert hasattr(game, 'running')
    assert hasattr(game, 'game_over')
    assert hasattr(game, 'score')


def test_snake_movement():
    """
    Test core snake movement functionality.
    
    This test focuses on the basic snake movement rule - that the snake
    moves in the correct direction and updates its segments accordingly.
    """
    # Create a snake at a known position
    initial_pos = (100, 100)
    snake = Snake(initial_position=initial_pos, segment_size=20, initial_length=3)
    
    # Verify initial segments
    segments = snake.get_segments()
    assert len(segments) == 3
    
    # Check that segments are positioned correctly
    expected_positions = [
        (100, 100),  # Head
        (80, 100),   # Segment 1
        (60, 100),   # Segment 2
    ]
    
    for i, (expected_x, expected_y) in enumerate(expected_positions):
        segment = segments[i]
        assert segment.x == expected_x
        assert segment.y == expected_y
    
    # Move the snake
    snake.move()
    
    # Check updated positions
    segments_after_move = snake.get_segments()
    expected_positions_after = [
        (120, 100),  # Head moved right
        (100, 100),  # Segment 1 now at previous head position
        (80, 100),   # Segment 2 now at previous segment 1 position
    ]
    
    for i, (expected_x, expected_y) in enumerate(expected_positions_after):
        segment = segments_after_move[i]
        assert segment.x == expected_x
        assert segment.y == expected_y


def test_food_generation():
    """
    Test food generation logic.
    
    This test ensures that food is generated at appropriate positions
    and respects the minimum distance from edges.
    """
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Create food instance
    food = Food(screen_width, screen_height, segment_size)
    
    # Check that food has a position
    position = food.get_position()
    assert position is not None
    assert isinstance(position, type(pygame.Rect(0, 0, segment_size, segment_size)))
    
    # Check that food position is within valid bounds
    # (valid range is constrained by min_distance_from_edge)
    min_distance = 40
    assert position.x >= min_distance
    assert position.y >= min_distance
    assert position.x <= screen_width - min_distance - segment_size
    assert position.y <= screen_height - min_distance - segment_size


def test_collision_detection():
    """
    Test core collision detection rules.
    
    This test focuses on a small core rule - checking collision between
    snake head and food.
    """
    # Create snake and food
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    food = Food(800, 600, 20)
    
    # Set food position to match snake head position
    food.position.x = 100
    food.position.y = 100
    
    # Check collision - should be true since they're at the same position
    head = snake.get_head()
    food_pos = food.get_position()
    
    collision_result = Collision.check_snake_food_collision(head, food_pos)
    assert collision_result is True
    
    # Check that no collision occurs when they are at different positions
    food.position.x = 200
    food.position.y = 200
    
    collision_result = Collision.check_snake_food_collision(head, food_pos)
    assert collision_result is False


def test_game_over_conditions():
    """
    Test that game over conditions are properly detected.
    
    This test ensures that game over conditions (boundary and self-collision)
    are correctly identified through the collision system.
    """
    # Create a snake near the boundary
    snake = Snake(initial_position=(10, 100), segment_size=20, initial_length=3)
    
    # Check boundary collision - head at edge should trigger game over
    boundary_collision = Collision.check_snake_boundary_collision(
        snake.get_head(), 800, 600, 20
    )
    assert boundary_collision is True
    
    # Create a snake that doesn't hit boundary but might hit itself
    # For this test, just verify the method exists and can be called
    segments = snake.get_segments()
    self_collision = Collision.check_snake_self_collision(segments, 20)
    assert isinstance(self_collision, bool)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
def test_game_initialization(mock_clock, mock_display, mock_init):
    """
    Integration test for full game initialization.
    
    This test ensures that the Game class can be initialized and sets up
    its basic properties correctly.
    """
    # Mock pygame functions to avoid actual initialization
    mock_init.return_value = None
    mock_display.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    # Create game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_snake_length=3)
    
    # Check that game was initialized properly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is True
    assert game.game_over is False
    assert game.score == 0
    
    # Check that game objects were created
    assert game.snake is not None
    assert game.food is not None
    assert game.clock is not None
    assert game.screen is not None