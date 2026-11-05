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
    """Test that the Game class can be initialized without errors."""
    # Initialize Pygame before creating Game instance
    pygame.init()
    
    # Create a game instance
    game = Game(window_width=800, window_height=600)
    
    # Verify game components were created
    assert game is not None
    assert game._window is not None
    assert game._snake is not None
    assert game._food is not None
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake at initial position
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Verify initial state
    assert snake.head == initial_pos
    assert snake.is_alive is True
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    expected_pos = (120, 100)  # Moving right by 20 pixels
    assert snake.head == expected_pos
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food()
    
    # Verify initial state
    assert food.is_eaten is True
    
    # Generate food in a test area
    game_area = (800, 600)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    food.generate_food(game_area, snake_segments)
    
    # Verify food was generated
    assert food.is_eaten is False
    assert food.position is not None
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    grid_size = 20
    
    result = Collision.check_food_collision(snake_head, food_position, grid_size)
    assert result is True
    
    # Test boundary collision
    position = (-10, 100)
    boundaries = (800, 600)
    
    result = Collision.check_boundary_collision(position, boundaries)
    assert result is True
    
    # Test self collision
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    
    result = Collision.check_self_collision(segments)
    assert result is True


def test_game_integration():
    """Test integration of core game components."""
    # Initialize Pygame
    pygame.init()
    
    # Create game instance
    game = Game(window_width=800, window_height=600)
    
    # Verify game objects are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._score == 0
    assert game._game_over is False
    
    # Test snake movement through one update cycle
    original_head = game._snake.head
    game._update()
    
    # Head should have moved
    assert game._snake.head != original_head
    
    # Clean up
    pygame.quit()