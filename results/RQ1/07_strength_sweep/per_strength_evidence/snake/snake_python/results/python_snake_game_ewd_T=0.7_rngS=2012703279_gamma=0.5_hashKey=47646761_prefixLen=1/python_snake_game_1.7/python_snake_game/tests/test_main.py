"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_importable():
    """Test that the Game class can be imported successfully."""
    assert Game is not None


def test_snake_importable():
    """Test that the Snake class can be imported successfully."""
    assert Snake is not None


def test_food_importable():
    """Test that the Food class can be imported successfully."""
    assert Food is not None


def test_collision_importable():
    """Test that the Collision class can be imported successfully."""
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake initializes with correct default values."""
    snake = Snake()
    assert snake.length == 1
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    snake = Snake(initial_position=(100, 100))
    initial_head = snake.head
    
    snake.move()
    
    # Head should have moved right by segment size (20)
    expected_head = (120, 100)
    assert snake.head == expected_head
    assert snake.length == 1


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    snake = Snake(initial_position=(100, 100))
    initial_length = snake.length
    
    snake.grow()
    
    assert snake.length == initial_length + 1
    # Tail should be at the same position as the old tail
    assert snake.get_positions()[-1] == (100, 100)


def test_snake_direction_change():
    """Test that Snake changes direction properly."""
    snake = Snake(initial_position=(100, 100))
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should be prevented)
    snake.change_direction((0, 1))
    # Direction should remain unchanged
    assert snake.direction == (0, -1)


def test_food_generation():
    """Test that Food generates at valid positions."""
    food = Food()
    position = food.get_position()
    
    # Position should be within screen bounds and grid-aligned
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] % food.grid_size == 0
    assert position[1] % food.grid_size == 0


def test_food_eaten_detection():
    """Test that Food correctly detects when it's eaten."""
    food = Food()
    food.position = (100, 100)
    
    # Should detect as eaten when snake head is at food position
    assert food.is_eaten((100, 100)) is True
    
    # Should not detect as eaten when snake head is elsewhere
    assert food.is_eaten((120, 100)) is False


def test_collision_boundary_detection():
    """Test that Collision correctly detects boundary collisions."""
    collision = Collision()
    
    # Should detect collision when head is outside boundaries
    assert collision.check_boundary_collision((-10, 100)) is True
    assert collision.check_boundary_collision((100, -10)) is True
    assert collision.check_boundary_collision((810, 100)) is True
    assert collision.check_boundary_collision((100, 610)) is True
    
    # Should not detect collision when head is inside boundaries
    assert collision.check_boundary_collision((100, 100)) is False


def test_collision_self_detection():
    """Test that Collision correctly detects self-collisions."""
    collision = Collision()
    
    # Create segments where head collides with body
    head_pos = (100, 100)
    segments = [(100, 100), (80, 100), (60, 100)]
    
    assert collision.check_self_collision(head_pos, segments) is True
    
    # Create segments where head does not collide with body
    head_pos = (120, 100)
    segments = [(100, 100), (80, 100), (60, 100)]
    
    assert collision.check_self_collision(head_pos, segments) is False


def test_collision_food_detection():
    """Test that Collision correctly detects food collisions."""
    collision = Collision()
    
    # Should detect collision when head is at food position
    assert collision.check_food_collision((100, 100), (100, 100)) is True
    
    # Should not detect collision when head is elsewhere
    assert collision.check_food_collision((120, 100), (100, 100)) is False


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.initial_speed == 10
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False


def test_game_reset():
    """Test that Game correctly resets its state."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    game.paused = True
    game.snake.grow()
    
    # Reset the game
    game.reset_game()
    
    # State should be reset
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False
    assert game.snake.length == 1
    assert game.snake.head == (100, 100)