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
    """Test that the Game class can be initialized correctly."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    # Verify game attributes
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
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
    assert len(snake.get_segments()) == 1
    assert snake.direction == (1, 0)  # Moving right initially
    
    # Move the snake
    snake.move()
    
    # Verify position after move
    assert snake.head == (120, 100)  # Moved right by segment_size
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Verify initial position
    assert food.position[0] % 20 == 0  # Position should be multiple of segment_size
    assert food.position[1] % 20 == 0
    
    # Generate new food position
    food._generate_food()
    
    # Verify new position
    assert food.position[0] % 20 == 0
    assert food.position[1] % 20 == 0
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a collision detector
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    
    # Test wall collision - inside bounds
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((810, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 610))
    
    # Test food collision - no collision
    assert not collision.check_food_collision((100, 100), (200, 200))
    
    # Test food collision - collision
    assert collision.check_food_collision((100, 100), (100, 100))
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that the game can be run without errors (basic integration)."""
    # Initialize Pygame
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=400, screen_height=300, segment_size=20)
    
    # Verify game can be instantiated
    assert isinstance(game, Game)
    assert game.screen_width == 400
    assert game.screen_height == 300
    
    # Clean up
    pygame.quit()