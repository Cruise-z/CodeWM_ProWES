"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that the head moved in the correct direction (right by default)
    new_head = snake.get_head_position()
    assert new_head[0] == initial_head[0] + 20  # x coordinate increased by segment size
    assert new_head[1] == initial_head[1]      # y coordinate unchanged


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial segments count
    initial_segments = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake has one more segment
    new_segments = len(snake.get_all_segments())
    assert new_segments == initial_segments + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Generate new food
    food.generate_food()
    
    # Check that food has a valid position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] >= 0
    assert position[1] >= 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Place food at snake's head position
    food.position = (100, 100)
    
    # Check food collision
    assert collision.check_food_collision(snake, food) is True
    
    # Move snake away from food
    snake.move()
    
    # Check that collision no longer occurs
    assert collision.check_food_collision(snake, food) is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create collision handler
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Create snake at boundary
    snake = Snake(initial_position=(0, 100), segment_size=20)
    
    # Check boundary collision (head at left edge)
    assert collision.check_boundary_collision(snake) is True
    
    # Move snake inside bounds
    snake.segments[0] = (100, 100)
    
    # Check that no collision occurs
    assert collision.check_boundary_collision(snake) is False


def test_self_collision():
    """Test self-collision detection."""
    # Create snake with overlapping segments
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.segments.append((100, 100))  # Add duplicate segment
    
    # Create collision handler
    collision = Collision()
    
    # Check self collision
    assert collision.check_self_collision(snake) is True
    
    # Create snake without self collision
    snake2 = Snake(initial_position=(100, 100), segment_size=20)
    snake2.segments.append((120, 100))  # Non-overlapping segment
    
    # Check no collision
    assert collision.check_self_collision(snake2) is False


def test_game_run():
    """Test that the game can be run without errors (basic runtime check)."""
    # This test mainly checks that we can create and run the game
    # without encountering import or instantiation errors
    
    # Create game instance
    game = Game()
    
    # Verify we can access game components
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')
    
    # Verify that the game can be instantiated with custom parameters
    game_custom = Game(screen_width=600, screen_height=400, segment_size=10)
    assert game_custom.screen_width == 600
    assert game_custom.screen_height == 400
    assert game_custom.segment_size == 10