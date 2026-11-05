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
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game attributes
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are properly initialized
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
    assert snake.length == 1
    assert snake.direction == (1, 0)  # Moving right initially
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Should have moved right by 20 pixels
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert snake.length == 2
    assert snake.head == (120, 100)
    
    # Change direction
    snake.change_direction((0, -1))  # Move up
    snake.move()
    
    # Verify new direction
    assert snake.head == (120, 80)  # Should have moved up by 20 pixels
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation logic."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food instance
    food = Food(segment_size=20)
    
    # Verify initial state
    assert food.is_eaten() is True
    assert food.position == (0, 0)
    
    # Generate food (using minimal parameters for testing)
    # We'll test with a small screen to ensure coverage
    screen_width, screen_height = 100, 100
    snake_segments = [(0, 0), (20, 0), (40, 0)]  # Snake occupying some space
    
    # Generate food
    food.generate_food(screen_width, screen_height, snake_segments)
    
    # Verify food was generated and is no longer marked as eaten
    assert food.is_eaten() is False
    assert food.position != (0, 0)  # Should have changed position
    
    # Verify food position is valid (within bounds)
    x, y = food.position
    assert 0 <= x < screen_width
    assert 0 <= y < screen_height
    assert x % 20 == 0  # Position should align to segment size
    assert y % 20 == 0
    
    # Consume food
    food.consume()
    
    # Verify food is now eaten
    assert food.is_eaten() is True
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection logic."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create collision detector
    collision = Collision(segment_size=20)
    
    # Test wall collision - inside bounds
    head_pos = (100, 100)
    screen_width, screen_height = 200, 200
    assert collision.check_wall_collision(head_pos, screen_width, screen_height) is False
    
    # Test wall collision - outside bounds (left)
    head_pos = (-10, 100)
    assert collision.check_wall_collision(head_pos, screen_width, screen_height) is True
    
    # Test wall collision - outside bounds (right)
    head_pos = (210, 100)
    assert collision.check_wall_collision(head_pos, screen_width, screen_height) is True
    
    # Test wall collision - outside bounds (top)
    head_pos = (100, -10)
    assert collision.check_wall_collision(head_pos, screen_width, screen_height) is True
    
    # Test wall collision - outside bounds (bottom)
    head_pos = (100, 210)
    assert collision.check_wall_collision(head_pos, screen_width, screen_height) is True
    
    # Test self collision - no collision case
    head_pos = (100, 100)
    snake_segments = [(100, 100), (120, 100), (140, 100)]
    assert collision.check_self_collision(head_pos, snake_segments) is False
    
    # Test self collision - collision case
    head_pos = (100, 100)
    snake_segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with itself
    assert collision.check_self_collision(head_pos, snake_segments) is True
    
    # Test food collision - no collision
    head_pos = (100, 100)
    food_pos = (120, 100)
    assert collision.check_food_collision(head_pos, food_pos) is False
    
    # Test food collision - collision
    head_pos = (100, 100)
    food_pos = (100, 100)
    assert collision.check_food_collision(head_pos, food_pos) is True
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that the game can be run without errors."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    assert game.snake.head == (400, 300)  # Centered on screen
    
    # Test that game can be initialized without error
    # Note: We're not actually running the full game loop here,
    # just ensuring initialization works
    
    # Clean up
    pygame.quit()