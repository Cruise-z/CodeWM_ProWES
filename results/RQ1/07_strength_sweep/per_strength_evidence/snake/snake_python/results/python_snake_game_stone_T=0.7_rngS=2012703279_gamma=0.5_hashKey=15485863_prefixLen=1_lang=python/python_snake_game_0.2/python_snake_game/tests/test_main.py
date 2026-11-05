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
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Verify initial game state
    assert game.running is False
    assert game.score == 0
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)
    assert snake.direction == (1, 0)  # Moving right initially
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert len(snake.segments) == 1
    assert snake.segments[0] == (120, 100)  # Moved 20 pixels right
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food position
    old_position = food.position
    food.generate_food()
    
    # Verify new position was generated
    assert food.position != old_position
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a collision detector
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test non-collision
    snake_head = (100, 100)
    food_position = (120, 100)
    assert collision.check_collision(snake_head, food_position) is False
    
    # Test boundary collision (inside)
    snake_head = (100, 100)
    assert collision.check_boundary_collision(snake_head) is False
    
    # Test boundary collision (outside)
    snake_head = (-10, 100)
    assert collision.check_boundary_collision(snake_head) is True
    
    # Clean up
    pygame.quit()


def test_snake_growth():
    """Test snake growth functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # New segment at tail position
    
    # Clean up
    pygame.quit()


def test_snake_direction_change():
    """Test snake direction change functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Moving right
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))  # Opposite of up
    assert snake.direction == (0, -1)  # Should remain up
    
    # Change to left
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)
    
    # Clean up
    pygame.quit()