"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized properly."""
    game = Game()
    
    # Verify game components are initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state is set correctly
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify position after move
    assert snake.get_head_position() == (120, 100)


def test_food_generation():
    """Test that food can be generated within valid bounds."""
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Generate food multiple times to ensure it stays within bounds
    for _ in range(100):
        food.generate_food()
        pos = food.get_position()
        
        # Verify position is within grid bounds
        assert 0 <= pos[0] < 20 * 20  # grid_width * segment_size
        assert 0 <= pos[1] < 15 * 20  # grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create a simple collision detector
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Create a snake at the origin
    snake = Snake(initial_position=(0, 0), initial_direction=(1, 0))
    
    # Create food at the same position as snake head
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    food.position = (0, 0)
    
    # Check collision - should detect food
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Create a snake at boundary
    boundary_snake = Snake(initial_position=(0, 0), initial_direction=(0, 1))
    
    # Check boundary collision - should detect boundary
    result = collision.check_collision(boundary_snake, food)
    assert result == "boundary"


def test_runtime_wiring():
    """Test that the main runtime entry point can be called without errors."""
    # This test ensures that the main components can be imported and used
    # as expected in the runtime environment
    
    # Test importing modules
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that we can create instances
    game = Game(screen_width=800, screen_height=600)
    assert game is not None