"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance with default settings
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.initial_speed == 10
    assert game.score == 0
    assert game.running is False
    assert game.game_over is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moving right by 20 pixels
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Move up
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    new_position = food.generate_food()
    
    # Verify new position is different (or could be the same, but valid)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a collision detector
    collision = Collision(grid_size=20)
    
    # Test collision with food
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    assert collision.check_collision(snake_segments, food_position) is True
    
    # Test no collision with food
    snake_segments = [(100, 100)]
    food_position = (120, 100)
    assert collision.check_collision(snake_segments, food_position) is False
    
    # Test self collision
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with body
    assert collision.check_self_collision(snake_segments) is True
    
    # Test no self collision
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # Clean up
    pygame.quit()


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Test wall collision
    # Set snake head to be at boundary
    game.snake = Snake(initial_position=(0, 0), segment_size=20)
    head_position = game.snake.head
    result = game.collision.check_wall_collision(
        head_position, 
        game.screen_width, 
        game.screen_height
    )
    assert result is True
    
    # Test normal position (should not collide)
    game.snake = Snake(initial_position=(100, 100), segment_size=20)
    head_position = game.snake.head
    result = game.collision.check_wall_collision(
        head_position, 
        game.screen_width, 
        game.screen_height
    )
    assert result is False
    
    # Clean up
    pygame.quit()