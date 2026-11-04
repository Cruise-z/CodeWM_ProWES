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
    """Test that the game can be initialized without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == 10
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Moving right initially
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moved right by 20 pixels
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert snake.length == 2
    
    # Change direction
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 80)  # Moved up by 20 pixels
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation and position tracking."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (or could be the same, but we check it's valid)
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Verify position is within grid bounds
    x, y = food.position
    assert 0 <= x < 40 * 20  # grid_width * segment_size
    assert 0 <= y < 30 * 20  # grid_height * segment_size
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a collision detector
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test wall collision - inside bounds
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside bounds (left)
    assert collision.check_wall_collision((-10, 100))
    
    # Test wall collision - outside bounds (right)
    assert collision.check_wall_collision((810, 100))
    
    # Test wall collision - outside bounds (top)
    assert collision.check_wall_collision((100, -10))
    
    # Test wall collision - outside bounds (bottom)
    assert collision.check_wall_collision((100, 610))
    
    # Test self collision - no collision case
    segments = [(100, 100), (80, 100), (60, 100)]
    assert not collision.check_self_collision((100, 100), segments)
    
    # Test self collision - collision case
    segments_with_collision = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert collision.check_self_collision((100, 100), segments_with_collision)
    
    # Clean up
    pygame.quit()


def test_game_integration():
    """Test integration of core components in a simple game scenario."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, 
                grid_width=40, grid_height=30, segment_size=20, initial_speed=10)
    
    # Verify initial state
    assert game.snake.head == (400, 300)  # Center of 40x30 grid with 20px segments
    assert game.score == 0
    assert game.game_over is False
    
    # Simulate a move
    original_head = game.snake.head
    game.snake.move()
    
    # Verify snake moved
    assert game.snake.head != original_head
    
    # Clean up
    pygame.quit()