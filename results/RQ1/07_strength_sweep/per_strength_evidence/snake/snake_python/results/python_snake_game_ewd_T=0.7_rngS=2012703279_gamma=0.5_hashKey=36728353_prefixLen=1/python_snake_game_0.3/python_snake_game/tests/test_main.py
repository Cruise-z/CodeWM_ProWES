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
    game = Game(screen_width=800, screen_height=600, grid_size=20)
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.score == 0
    assert game.running is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert snake.get_head_position() == (120, 100)  # Moving right by 20px
    
    # Change direction and move again
    snake.change_direction((0, -20))  # Move up
    snake.move()
    
    # Verify new position
    assert snake.get_head_position() == (120, 80)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial position is set
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2
    
    # Store original position
    original_pos = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Verify new position is different (or could be the same due to randomness)
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create game objects
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Test food collision (when snake head is at food position)
    snake.segments = [(100, 100)]  # Set snake head to food position
    food.position = (100, 100)  # Set food to same position
    
    assert Collision.check_food_collision(snake, food) is True
    
    # Test no collision
    snake.segments = [(100, 100)]
    food.position = (120, 100)
    
    assert Collision.check_food_collision(snake, food) is False
    
    # Test boundary collision (head outside screen)
    snake.segments = [(-10, 100)]  # Head outside left boundary
    
    assert Collision.check_boundary_collision(snake, 800, 600) is True
    
    # Test no boundary collision
    snake.segments = [(100, 100)]
    
    assert Collision.check_boundary_collision(snake, 800, 600) is False
    
    # Test self collision
    snake.segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    
    assert Collision.check_self_collision(snake) is True
    
    # Test no self collision
    snake.segments = [(100, 100), (120, 100), (140, 100)]
    
    assert Collision.check_self_collision(snake) is False
    
    # Clean up
    pygame.quit()


def test_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a minimal game instance to verify wiring
    game = Game()
    
    # Verify we can access game components
    assert game.snake is not None
    assert game.food is not None
    assert game.screen is not None
    
    # Clean up
    pygame.quit()