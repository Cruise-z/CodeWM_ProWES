"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that the game object was created successfully
    assert game is not None
    assert isinstance(game, Game)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position)
    
    # Verify initial state
    assert snake.get_length() == 1
    assert snake.get_position() == initial_position
    
    # Move the snake
    snake.move()
    
    # Verify position changed correctly (moving right by default)
    expected_position = (120, 100)  # segment_size = 20, moved right
    assert snake.get_position() == expected_position


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position=initial_position)
    
    # Verify initial state
    assert snake.get_length() == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.get_length() == 2
    
    # Verify the new segment is at the same position as the old tail
    segments = snake.get_segments()
    assert segments[-1] == segments[-2]


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with a simple grid
    grid_size = (10, 10)
    food = Food(grid_size=grid_size)
    
    # Verify initial state
    assert food.is_eaten() is True
    
    # Generate food (this requires snake segments, so create a simple snake)
    snake = Snake(initial_position=(0, 0))
    food.generate_food(snake.get_segments())
    
    # Verify food is no longer marked as eaten
    assert food.is_eaten() is False
    
    # Verify food position is within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < grid_size[0] * 20  # 20 is segment_size
    assert 0 <= pos[1] < grid_size[1] * 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    grid_size = (10, 10)
    collision = Collision(grid_size=grid_size)
    
    # Test wall collision - head outside boundaries
    head_position = (-10, 50)
    assert collision.check_wall_collision(head_position) is True
    
    # Test wall collision - head inside boundaries
    head_position = (50, 50)
    assert collision.check_wall_collision(head_position) is False
    
    # Test self collision - head at same position as body segment
    segments = [(100, 100), (80, 100), (60, 100)]
    head_position = (100, 100)
    assert collision.check_self_collision(head_position, segments) is True
    
    # Test self collision - head not at body segment
    segments = [(100, 100), (80, 100), (60, 100)]
    head_position = (120, 100)
    assert collision.check_self_collision(head_position, segments) is False
    
    # Test food collision - head at food position
    head_position = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(head_position, food_position) is True
    
    # Test food collision - head not at food position
    head_position = (100, 100)
    food_position = (120, 100)
    assert collision.check_food_collision(head_position, food_position) is False


def test_game_integration():
    """Test integration of core components in a minimal game scenario."""
    # Create a minimal game instance
    game = Game(screen_width=200, screen_height=200, grid_width=10, grid_height=10)
    
    # Verify game components were initialized
    assert game is not None
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Verify snake starts in center
    head_pos = game._snake.get_position()
    expected_center = (100, 100)  # grid_width//2 * segment_size = 5*20
    assert head_pos == expected_center
    
    # Verify food is generated
    game._food.generate_food(game._snake.get_segments())
    assert game._food.is_eaten() is False
    
    # Verify snake can change direction
    original_direction = game._snake._direction
    game._snake.change_direction((0, -1))  # Up
    assert game._snake._direction != original_direction
    assert game._snake._direction == (0, -1)
    
    # Verify snake can move
    initial_segments = game._snake.get_segments()
    game._snake.move()
    new_segments = game._snake.get_segments()
    assert len(new_segments) == len(initial_segments)
    
    # Verify snake grew when instructed
    game._snake.grow()
    grown_segments = game._snake.get_segments()
    assert len(grown_segments) == len(new_segments) + 1