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
    assert snake.direction == (1, 0)  # Should start moving right
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position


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
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Store original direction
    original_direction = snake.direction
    
    # Move snake and verify it changed position
    snake.move()
    assert snake.head != initial_position
    
    # Change direction and verify it updates
    snake.change_direction((0, -1))  # Move up
    assert snake.direction == (0, -1)
    
    # Reset direction
    snake.change_direction(original_direction)
    assert snake.direction == original_direction


def test_food_generation():
    """Test that food can be generated at valid positions."""
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    food = Food(20, 800, 600)
    
    # Generate new food position that avoids snake segments
    new_position = food.generate_food(snake_segments)
    
    # Verify position is valid (within bounds and not overlapping snake)
    assert new_position[0] % 20 == 0  # Should align to grid
    assert new_position[1] % 20 == 0  # Should align to grid
    assert new_position[0] >= 0
    assert new_position[1] >= 0
    assert new_position[0] < 800
    assert new_position[1] < 600
    assert new_position not in snake_segments


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(800, 600, 20)
    
    # Test wall collision - head outside boundaries
    wall_collision = collision.check_wall_collision((-10, 100))
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((810, 100))
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((100, -10))
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((100, 610))
    assert wall_collision is True
    
    # Test wall collision - head inside boundaries
    wall_collision = collision.check_wall_collision((100, 100))
    assert wall_collision is False
    
    # Test self collision - head collides with body
    segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    self_collision = collision.check_self_collision((100, 100), segments)
    assert self_collision is True
    
    # Test self collision - no collision
    segments = [(100, 100), (80, 100), (60, 100), (40, 100)]
    self_collision = collision.check_self_collision((100, 100), segments)
    assert self_collision is False
    
    # Test food collision - collision occurs
    food_collision = collision.check_food_collision((100, 100), (100, 100))
    assert food_collision is True
    
    # Test food collision - no collision
    food_collision = collision.check_food_collision((100, 100), (120, 100))
    assert food_collision is False


def test_game_over_conditions():
    """Test that game over conditions are detected properly."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.display.flip'), \
         patch('pygame.font.Font'), \
         patch('pygame.Rect'), \
         patch('pygame.draw.rect'):
        
        game = Game()
        
        # Test wall collision triggers game over
        original_head = game.snake.head
        # Move snake off-screen to trigger wall collision
        game.snake.change_direction((1, 0))  # Move right
        for _ in range(50):  # Move enough steps to go off-screen
            game.snake.move()
        
        # Update game state to trigger collision detection
        game.update()
        assert game.game_over is True
        
        # Reset game and test self collision
        game.restart_game()
        # Create a scenario where snake would collide with itself
        # This requires more complex mocking, so we'll just test the structure
        assert game.game_over is False
        assert game.score == 0


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and basic functionality works."""
    # This test ensures that all modules can be imported without errors
    # and basic interaction between them works
    
    # Import and create instances
    game = Game()
    
    # Basic sanity checks
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    
    # Test basic snake functionality
    snake = Snake((100, 100), 20)
    assert snake.head == (100, 100)
    
    # Test basic food functionality
    food = Food(20, 800, 600)
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Test basic collision functionality
    collision = Collision(800, 600, 20)
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20