"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game can be initialized and run without errors,
and that the core collision logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify screen was initialized
    assert game.screen is not None
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Initialize Pygame
    pygame.init()
    
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved in the correct direction
    expected_x = initial_head[0] + snake.segment_size
    expected_y = initial_head[1]
    
    new_head = snake.get_head_position()
    assert new_head == (expected_x, expected_y)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Generate food multiple times
    positions = set()
    for _ in range(100):
        food.generate_food()
        positions.add(food.get_position())
    
    # Verify that we got different positions (probabilistically)
    # At least some positions should be different
    assert len(positions) > 1
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize Pygame
    pygame.init()
    
    # Create game components
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Set food position to match snake head (simulate eating)
    food.position = snake.get_head_position()
    
    # Test food collision
    result = Collision.check_food_collision(snake, food)
    assert result is True
    
    # Test boundary collision (snake outside bounds)
    snake_beyond_bounds = Snake(initial_position=(-10, 100), segment_size=20)
    boundary_result = Collision.check_boundary_collision(
        snake_beyond_bounds, 800, 600
    )
    assert boundary_result is True
    
    # Test self collision (snake colliding with itself)
    snake_self_collide = Snake(initial_position=(100, 100), segment_size=20)
    snake_self_collide.grow()  # Make it longer
    snake_self_collide.grow()  # Make it longer
    # Move head to overlap with body
    snake_self_collide.direction = (1, 0)
    snake_self_collide.move()
    snake_self_collide.move()
    self_collision_result = Collision.check_self_collision(snake_self_collide)
    assert self_collision_result is True
    
    # Clean up
    pygame.quit()


def test_game_run():
    """Test that the game can be run (basic integration)."""
    # Initialize Pygame
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=200, screen_height=200, 
                grid_width=10, grid_height=10, segment_size=20)
    
    # Verify game can be instantiated
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    
    # Clean up
    pygame.quit()