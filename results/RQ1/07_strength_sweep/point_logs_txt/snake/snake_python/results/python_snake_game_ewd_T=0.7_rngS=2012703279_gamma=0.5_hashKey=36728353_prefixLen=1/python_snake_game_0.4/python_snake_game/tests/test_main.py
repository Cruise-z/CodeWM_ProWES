"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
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
    
    # Verify that all required components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Verify the snake moved correctly
    new_head = snake.get_head_position()
    assert new_head == (120, 100)  # Should have moved right by 20 pixels


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial segment count
    initial_segments = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    
    # Verify the snake grew by one segment
    new_segments = len(snake.get_all_segments())
    assert new_segments == initial_segments + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Generate new food position
    food.generate_food()
    
    # Verify food position is within bounds
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] <= food.screen_width - food.grid_size
    assert 0 <= pos[1] <= food.screen_height - food.grid_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    
    # Test snake-food collision (should be false initially)
    assert not collision.check_snake_food_collision(snake, food)
    
    # Position food at snake head
    food.position = (100, 100)
    
    # Test snake-food collision (should be true now)
    assert collision.check_snake_food_collision(snake, food)
    
    # Test boundary collision (snake at edge)
    snake_boundary = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_snake_boundary_collision(snake_boundary)
    
    # Test self collision (snake with self-intersecting segments)
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.segments = [(100, 100), (120, 100), (100, 100)]  # Self intersecting
    assert collision.check_snake_self_collision(snake_self)


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    
    # Test boundary collision
    snake_boundary = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_game_over(snake_boundary)
    
    # Test self collision
    snake_self = Snake(initial_position=(100, 100), segment_size=20)
    snake_self.segments = [(100, 100), (120, 100), (100, 100)]
    assert collision.check_game_over(snake_self)
    
    # Test normal case (no collision)
    assert not collision.check_game_over(snake)