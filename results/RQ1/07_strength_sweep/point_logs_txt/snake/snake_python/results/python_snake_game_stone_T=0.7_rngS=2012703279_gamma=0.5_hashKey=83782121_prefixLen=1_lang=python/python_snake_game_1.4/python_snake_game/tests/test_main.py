"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality without UI dependencies.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert game._initial_speed == 10


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    snake = Snake()
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    food = Food()
    assert food.position[0] % 20 == 0  # Position should align with segment size
    assert food.position[1] % 20 == 0  # Position should align with segment size


def test_collision_initialization():
    """Test that the Collision class can be initialized with default parameters."""
    collision = Collision()
    assert collision._segment_size == 20


def test_snake_movement():
    """Test that the snake moves correctly in the default direction."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    initial_head = snake.head
    
    snake.move()
    new_head = snake.head
    
    # Head should have moved one segment size to the right
    assert new_head[0] == initial_head[0] + 20
    assert new_head[1] == initial_head[1]


def test_snake_growth():
    """Test that the snake grows when instructed to."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    initial_length = len(snake.segments)
    
    snake.grow()
    new_length = len(snake.segments)
    
    # Snake should have grown by one segment
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food generates at a valid position."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    new_position = food.position
    
    # New position should be different from old one (probabilistically)
    # Just verify it's within bounds and aligned properly
    assert new_position[0] % 20 == 0
    assert new_position[1] % 20 == 0
    assert 0 <= new_position[0] <= 780
    assert 0 <= new_position[1] <= 580


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Place food at snake's head position
    food._position = (100, 100)
    
    collision = Collision(segment_size=20)
    result = collision.check_collision(snake.segments, food.position)
    
    assert result is True


def test_self_collision_detection():
    """Test collision detection when snake collides with itself."""
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Manually create a self-collision scenario
    # This simulates having the snake head at (100, 100) and another segment also at (100, 100)
    snake._segments = [(100, 100), (80, 100), (60, 100)]
    
    collision = Collision(segment_size=20)
    result = collision.check_self_collision(snake.segments)
    
    assert result is True


def test_game_reset():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._speed = 15
    
    # Reset game
    game._reset_game()
    
    # Verify reset
    assert game.score == 0
    assert game.game_over is False
    assert game._speed == 10  # Should reset to initial speed


def test_direction_change_prevention():
    """Test that snake cannot turn 180 degrees."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Try to turn left (opposite of current direction)
    snake.change_direction((-1, 0))
    
    # Direction should remain unchanged
    assert snake.direction == (1, 0)
    
    # Try to turn up (valid change)
    snake.change_direction((0, -1))
    
    # Direction should now be up
    assert snake.direction == (0, -1)