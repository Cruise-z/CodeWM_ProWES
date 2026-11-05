"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly instantiated
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake()
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Verify the head position changed correctly
    expected_head = (120, 100)  # 100 + 1 * 20
    assert snake.head == expected_head


def test_food_generation():
    """Test food generation functionality."""
    # Create a food instance
    food = Food()
    
    # Verify initial position is set
    assert food.position is not None
    
    # Verify the position is within grid bounds
    # Grid size is (20, 20), segment size is 20
    # So valid positions are multiples of 20 within 0-380
    pos_x, pos_y = food.position
    assert pos_x % 20 == 0
    assert pos_y % 20 == 0
    assert 0 <= pos_x <= 380  # 20 * 20 - 20
    assert 0 <= pos_y <= 380  # 20 * 20 - 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a collision detector
    collision = Collision()
    
    # Test collision with food - no collision initially
    snake_segments = [(100, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(snake_segments, food_position)
    assert result is False
    
    # Test collision with food - collision when head matches food position
    food_position = (100, 100)
    result = collision.check_collision(snake_segments, food_position)
    assert result is True


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create a collision detector
    collision = Collision(screen_size=(800, 600))
    
    # Test no collision - head inside boundary
    snake_segments = [(100, 100)]
    result = collision.check_boundary_collision(snake_segments)
    assert result is False
    
    # Test collision - head outside boundary (left)
    snake_segments = [(-10, 100)]
    result = collision.check_boundary_collision(snake_segments)
    assert result is True
    
    # Test collision - head outside boundary (top)
    snake_segments = [(100, -10)]
    result = collision.check_boundary_collision(snake_segments)
    assert result is True
    
    # Test collision - head outside boundary (right)
    snake_segments = [(810, 100)]
    result = collision.check_boundary_collision(snake_segments)
    assert result is True
    
    # Test collision - head outside boundary (bottom)
    snake_segments = [(100, 610)]
    result = collision.check_boundary_collision(snake_segments)
    assert result is True


def test_self_collision():
    """Test self collision detection."""
    # Create a collision detector
    collision = Collision()
    
    # Test no collision - snake has only head
    snake_segments = [(100, 100)]
    result = collision.check_self_collision(snake_segments)
    assert result is False
    
    # Test no collision - snake has head and body but no overlap
    snake_segments = [(100, 100), (120, 100)]
    result = collision.check_self_collision(snake_segments)
    assert result is False
    
    # Test collision - head collides with body
    snake_segments = [(100, 100), (120, 100), (100, 100)]
    result = collision.check_self_collision(snake_segments)
    assert result is True


def test_runtime_wiring():
    """Test that the main components work together correctly."""
    # This test ensures basic runtime wiring works
    # It creates instances and calls methods that connect the components
    
    # Create all game components
    snake = Snake()
    food = Food()
    collision = Collision()
    game = Game()
    
    # Verify they are all correctly created
    assert snake is not None
    assert food is not None
    assert collision is not None
    assert game is not None
    
    # Test that the game can be initialized without errors
    # This validates the protocol-level runtime entry
    try:
        # This won't actually run the game but will validate setup
        assert hasattr(game, 'snake')
        assert hasattr(game, 'food') 
        assert hasattr(game, 'collision')
        assert hasattr(game, 'score')
        assert hasattr(game, 'game_over')
        assert hasattr(game, 'screen_size')
        assert hasattr(game, 'fps')
    except Exception as e:
        raise AssertionError(f"Runtime wiring failed: {e}")