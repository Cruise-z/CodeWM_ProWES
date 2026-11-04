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
    

def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at (120, 100) since default direction is right
    assert snake.get_head_position() == (120, 100)
    
    # Grow the snake
    snake.grow()
    
    # After growing, there should be 2 segments
    assert len(snake.get_segments()) == 2


def test_core_rule_food_generation():
    """Test that food can be generated and positioned correctly."""
    # Create food in a 40x30 grid with segment size 20
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    
    # Generate new food position
    food._generate_food()
    
    # Position should still be a tuple of two integers
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert isinstance(pos[0], int)
    assert isinstance(pos[1], int)


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector for a 40x30 grid with segment size 20
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test self collision detection with no segments (edge case)
    segments = []
    result = collision.check_collision_with_self(segments)
    assert result is False
    
    # Test self collision detection with one segment
    segments = [(100, 100)]
    result = collision.check_collision_with_self(segments)
    assert result is False
    
    # Test self collision detection with two segments, head at (100, 100)
    segments = [(100, 100), (80, 100)]  # Head at (100, 100)
    result = collision.check_collision_with_self(segments)
    assert result is False
    
    # Test self collision detection with head colliding with body
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body segment
    result = collision.check_collision_with_self(segments)
    assert result is True


def test_core_rule_boundary_collision():
    """Test boundary collision detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test position inside boundaries
    inside_pos = (100, 100)
    result = collision.check_collision_with_boundary(inside_pos)
    assert result is False
    
    # Test position outside left boundary
    left_boundary_pos = (-20, 100)
    result = collision.check_collision_with_boundary(left_boundary_pos)
    assert result is True
    
    # Test position outside top boundary
    top_boundary_pos = (100, -20)
    result = collision.check_collision_with_boundary(top_boundary_pos)
    assert result is True
    
    # Test position outside right boundary
    right_boundary_pos = (800, 100)
    result = collision.check_collision_with_boundary(right_boundary_pos)
    assert result is True
    
    # Test position outside bottom boundary
    bottom_boundary_pos = (100, 600)
    result = collision.check_collision_with_boundary(bottom_boundary_pos)
    assert result is True


def test_core_rule_food_collection():
    """Test food collection detection."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test when snake head is at food position
    snake_head = (100, 100)
    food_pos = (100, 100)
    result = collision.check_food_collection(snake_head, food_pos)
    assert result is True
    
    # Test when snake head is not at food position
    snake_head = (100, 100)
    food_pos = (120, 100)
    result = collision.check_food_collection(snake_head, food_pos)
    assert result is False


def test_game_initialization():
    """Test that game initializes correctly."""
    game = Game()
    
    # Verify game attributes are set
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20
    assert game._score == 0
    assert game._game_over is False


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake(initial_position=(100, 100))
    
    # Test changing direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Test changing direction to down
    snake.change_direction((0, 1))
    assert snake._direction == (0, 1)
    
    # Test changing direction to left
    snake.change_direction((-1, 0))
    assert snake._direction == (-1, 0)
    
    # Test changing direction to right
    snake.change_direction((1, 0))
    assert snake._direction == (1, 0)
    
    # Test preventing 180-degree turn (should not change direction)
    snake.change_direction((0, 1))  # Going down
    snake.change_direction((0, -1))  # Trying to go up (opposite)
    assert snake._direction == (0, 1)  # Should remain going down


def test_snake_reset():
    """Test snake reset functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Grow the snake first
    snake.grow()
    assert len(snake.get_segments()) == 2
    
    # Change direction
    snake.change_direction((0, -1))
    
    # Reset snake
    snake.reset((200, 200))
    
    # Verify reset state
    assert snake.get_head_position() == (200, 200)
    assert len(snake.get_segments()) == 1
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_generation_no_overlap():
    """Test that food generation avoids snake positions."""
    # Create a snake at position (100, 100)
    snake = Snake(initial_position=(100, 100))
    
    # Create food with the same grid parameters as snake
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Generate food avoiding snake positions
    food.generate_food(snake.get_segments())
    
    # Verify food position is not overlapping with snake
    food_pos = food.get_position()
    snake_segments = snake.get_segments()
    assert food_pos not in snake_segments