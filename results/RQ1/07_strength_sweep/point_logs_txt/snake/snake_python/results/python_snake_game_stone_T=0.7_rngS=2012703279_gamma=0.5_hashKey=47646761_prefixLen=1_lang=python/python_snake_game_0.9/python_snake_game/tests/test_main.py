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
    assert game is not None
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
    snake = Snake(initial_position=(100, 100))
    
    # Verify initial state
    assert snake.length == 1
    assert snake.head == (100, 100)
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.head == (120, 100)  # Moving right by segment size (20)
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    
    # Verify new position
    assert snake.head == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food(grid_width=40, grid_height=30)
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (or could be the same, but we're just checking it generates)
    assert food.position is not None
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create collision detector
    collision = Collision(grid_width=40, grid_height=30)
    
    # Test wall collision - inside bounds
    assert not collision.check_wall_collision((100, 100))
    
    # Test wall collision - outside bounds
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((810, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 610))
    
    # Test self collision with empty segments (should not collide)
    segments = [(100, 100)]
    assert not collision.check_self_collision((100, 100), segments)
    
    # Test self collision with matching segment
    segments = [(100, 100), (80, 100)]
    assert not collision.check_self_collision((100, 100), segments)  # Head doesn't collide with body
    
    # Test self collision with head matching body segment
    segments = [(100, 100), (100, 100)]
    assert collision.check_self_collision((100, 100), segments)
    
    # Clean up
    pygame.quit()


def test_game_loop_basic():
    """Test basic game loop functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=400, screen_height=300, 
                grid_width=20, grid_height=15, segment_size=20)
    
    # Verify game can be instantiated
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify initial snake position
    initial_head = game.snake.head
    expected_initial_head = (200, 150)  # Center of 20x15 grid with 20px segments
    assert initial_head == expected_initial_head
    
    # Clean up
    pygame.quit()