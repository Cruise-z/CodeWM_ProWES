"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake.direction == (1, 0)  # Should start moving right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 800, 600)
    
    # Verify initial state
    assert food.segment_size == 20
    assert food.screen_width == 800
    assert food.screen_height == 600
    # Position should be set but we don't check exact values since they're random


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(800, 600, 20)
    
    # Verify initial state
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake((100, 100), 20)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move snake right (default direction)
    snake.move()
    assert snake.head[0] == initial_head[0] + 20  # Move 20 pixels right
    assert snake.head[1] == initial_head[1]      # No vertical movement
    
    # Change direction up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head[0] == initial_head[0] + 20  # Still horizontal
    assert snake.head[1] == initial_head[1] - 20  # Move 20 pixels up


def test_food_generation():
    """Test that food can be generated at valid positions."""
    snake = Snake((100, 100), 20)
    food = Food(20, 800, 600)
    
    # Generate food and ensure it's not at snake's initial position
    food_pos = food.generate_food(snake.segments)
    
    # Food should be placed at a valid grid position
    assert food_pos[0] % 20 == 0  # Multiple of segment size
    assert food_pos[1] % 20 == 0  # Multiple of segment size
    assert food_pos[0] >= 0       # Within screen bounds
    assert food_pos[1] >= 0       # Within screen bounds
    assert food_pos[0] < 800      # Within screen bounds
    assert food_pos[1] < 600      # Within screen bounds


def test_collision_detection():
    """Test that collision detection works correctly."""
    collision = Collision(800, 600, 20)
    snake = Snake((100, 100), 20)
    
    # Test wall collision - head at boundary
    wall_collision = collision.check_wall_collision((-10, 100))  # Left boundary
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((810, 100))  # Right boundary
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((100, -10))  # Top boundary
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((100, 610))  # Bottom boundary
    assert wall_collision is True
    
    # Test no wall collision - head inside boundary
    wall_collision = collision.check_wall_collision((100, 100))
    assert wall_collision is False
    
    # Test self collision - snake head collides with itself
    snake.segments = [(100, 100), (80, 100), (60, 100)]  # Three segments
    self_collision = collision.check_self_collision((100, 100), snake.segments)
    assert self_collision is True
    
    # Test no self collision - head doesn't collide with body
    snake.segments = [(100, 100), (80, 100), (60, 100)]
    self_collision = collision.check_self_collision((120, 100), snake.segments)
    assert self_collision is False
    
    # Test food collision
    food_pos = (100, 100)
    food_collision = collision.check_food_collision((100, 100), food_pos)
    assert food_collision is True
    
    food_collision = collision.check_food_collision((120, 100), food_pos)
    assert food_collision is False


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'):
        game = Game()
        
        # Test wall collision causes game over
        original_head = game.snake.head
        game.snake._segments = [(-20, 100)]  # Move head outside left boundary
        game.update()
        assert game.game_over is True
        
        # Reset game state
        game.restart_game()
        assert game.game_over is False
        
        # Test self collision causes game over
        game.snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with body
        game.update()
        assert game.game_over is True


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running a simple sequence."""
    # This test ensures that all modules can be imported and basic interactions work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that we can create instances of all classes
    game = Game()
    snake = Snake((100, 100), 20)
    food = Food(20, 800, 600)
    collision = Collision(800, 600, 20)
    
    # Basic functionality tests
    assert game.snake is not None
    assert snake.head is not None
    assert food.position is not None
    assert collision.screen_width == 800
    
    # Test basic method calls without errors
    snake.move()
    snake.change_direction((0, -1))
    snake.grow()
    
    food.generate_food(snake.segments)
    
    collision.check_wall_collision((100, 100))
    collision.check_self_collision((100, 100), snake.segments)
    collision.check_food_collision((100, 100), food.get_position())