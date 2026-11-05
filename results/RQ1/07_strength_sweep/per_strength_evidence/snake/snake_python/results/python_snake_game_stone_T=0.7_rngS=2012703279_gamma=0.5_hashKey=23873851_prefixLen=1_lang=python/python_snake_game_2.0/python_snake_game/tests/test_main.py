"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring protocol compliance.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Test imports - these should be importable without errors
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that all modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    snake = Snake()
    food = Food()
    game = Game()
    
    # Verify basic functionality
    assert snake is not None
    assert food is not None
    assert game is not None


def test_core_rule_food_collision():
    """Test the core rule: snake-head food collision detection."""
    # Create test data
    snake_head = (100, 100)
    food_position = (100, 100)
    segment_size = 20
    
    # Test collision detection
    collision_result = Collision.check_food_collision(
        snake_head, food_position, segment_size
    )
    
    # Verify collision occurs when positions match
    assert collision_result is True
    
    # Test no collision when positions don't match
    food_position_different = (120, 100)
    collision_result = Collision.check_food_collision(
        snake_head, food_position_different, segment_size
    )
    
    assert collision_result is False


def test_core_rule_boundary_collision():
    """Test the core rule: snake-head boundary collision detection."""
    # Test inside boundary - should not collide
    snake_head_inside = (100, 100)
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    collision_result = Collision.check_boundary_collision(
        snake_head_inside, screen_width, screen_height, segment_size
    )
    
    assert collision_result is False
    
    # Test collision with left boundary
    snake_head_left = (-20, 100)
    collision_result = Collision.check_boundary_collision(
        snake_head_left, screen_width, screen_height, segment_size
    )
    
    assert collision_result is True
    
    # Test collision with top boundary
    snake_head_top = (100, -20)
    collision_result = Collision.check_boundary_collision(
        snake_head_top, screen_width, screen_height, segment_size
    )
    
    assert collision_result is True
    
    # Test collision with right boundary
    snake_head_right = (800, 100)
    collision_result = Collision.check_boundary_collision(
        snake_head_right, screen_width, screen_height, segment_size
    )
    
    assert collision_result is True
    
    # Test collision with bottom boundary
    snake_head_bottom = (100, 600)
    collision_result = Collision.check_boundary_collision(
        snake_head_bottom, screen_width, screen_height, segment_size
    )
    
    assert collision_result is True


def test_core_rule_self_collision():
    """Test the core rule: snake self-collision detection."""
    # Test no collision with empty segments list
    segments_empty = []
    result = Collision.check_self_collision(segments_empty)
    assert result is False
    
    # Test no collision with single segment
    segments_single = [(100, 100)]
    result = Collision.check_self_collision(segments_single)
    assert result is False
    
    # Test no collision with two different segments
    segments_different = [(100, 100), (120, 100)]
    result = Collision.check_self_collision(segments_different)
    assert result is False
    
    # Test collision with repeated segment
    segments_collision = [(100, 100), (120, 100), (100, 100)]
    result = Collision.check_self_collision(segments_collision)
    assert result is True


def test_game_initialization():
    """Test that Game can be initialized properly."""
    # Test default initialization
    game = Game()
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'score')
    assert hasattr(game, 'running')
    assert hasattr(game, 'clock')
    
    # Test custom initialization
    game_custom = Game(screen_width=600, screen_height=400, segment_size=10)
    assert game_custom.screen_width == 600
    assert game_custom.screen_height == 400
    assert game_custom.segment_size == 10


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move snake
    snake.move()
    head_position = snake.get_head_position()
    assert head_position == (120, 100)  # Moving right by segment_size
    
    # Check segments after movement
    segments = snake.get_segments()
    assert len(segments) == 1
    assert segments[0] == (120, 100)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial state
    assert len(snake.get_segments()) == 1
    
    # Grow snake
    snake.grow()
    segments = snake.get_segments()
    assert len(segments) == 2
    assert segments[1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test food generation functionality."""
    food = Food()
    
    # Check initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert isinstance(pos[0], int)
    assert isinstance(pos[1], int)
    
    # Generate new food and verify it's different
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Positions might be the same due to randomness, but we verify it's a valid position
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2
    assert isinstance(new_pos[0], int)
    assert isinstance(new_pos[1], int)


def test_direction_change():
    """Test snake direction change functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial direction should be right
    assert snake.direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((0, 1))  # Trying to go down
    assert snake.direction == (0, -1)  # Should remain up


def test_main_function_exists():
    """Test that the main function exists and is callable."""
    # Import main function from Main.py
    from Main import main
    
    # Verify it's callable
    assert callable(main)
    
    # Verify it returns a string
    result = main()
    assert isinstance(result, str)