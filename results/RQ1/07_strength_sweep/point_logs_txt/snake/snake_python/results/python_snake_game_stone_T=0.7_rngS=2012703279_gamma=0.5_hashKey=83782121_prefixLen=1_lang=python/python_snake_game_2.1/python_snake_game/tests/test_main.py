"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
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
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify game state defaults
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False
    
    # Cleanup
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.length == 1
    assert snake.head == (100, 100)
    
    # Move the snake
    snake.move()
    
    # Verify head position changed
    assert snake.head == (120, 100)  # Moving right by segment size
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == 2
    
    # Cleanup
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is set
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2
    
    # Generate new food
    old_position = food.get_position()
    food.generate_food()
    
    # Verify new position is different (or could be the same, but we're testing the method works)
    assert isinstance(food.get_position(), tuple)
    
    # Cleanup
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a collision detector
    collision = Collision(grid_size=20)
    
    # Test collision with food (same position)
    snake_segments = [(100, 100)]
    food_position = (100, 100)
    
    assert collision.check_collision(snake_segments, food_position) is True
    
    # Test collision with food (different positions)
    food_position = (120, 100)
    assert collision.check_collision(snake_segments, food_position) is False
    
    # Test self collision (head collides with body)
    snake_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with segment at index 3
    assert collision.check_self_collision(snake_segments) is True
    
    # Test no self collision
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision(snake_segments) is False
    
    # Cleanup
    pygame.quit()


def test_game_integration():
    """Test integration of core components in the game."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, grid_size=20)
    
    # Verify game components are properly wired
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial state
    assert game.snake.length == 1
    assert game.score == 0
    assert game.game_over is False
    
    # Test that snake can change direction
    original_direction = game.snake.direction
    game.snake.change_direction((0, -20))  # Up
    assert game.snake.direction != original_direction
    
    # Cleanup
    pygame.quit()