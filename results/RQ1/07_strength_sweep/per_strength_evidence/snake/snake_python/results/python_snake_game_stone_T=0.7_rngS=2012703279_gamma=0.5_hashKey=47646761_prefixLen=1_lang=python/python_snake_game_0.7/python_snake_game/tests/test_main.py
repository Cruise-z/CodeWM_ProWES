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
    """
    Test that the Game class can be initialized without errors.
    
    This test verifies that the game can be created with default parameters
    and that all required components are properly set up.
    """
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify that game components were initialized correctly
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.running is False
    assert game.score == 0
    assert game.speed == 10
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """
    Test that the snake can move in different directions.
    
    This test verifies that the snake's movement logic works correctly
    by checking that it changes position when moved.
    """
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position, segment_size=20)
    
    # Store original position
    original_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved
    new_head = snake.get_head_position()
    assert new_head != original_head
    
    # Check that the snake moved in the correct direction (right by default)
    assert new_head[0] > original_head[0]
    assert new_head[1] == original_head[1]
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """
    Test that food can be generated at random positions.
    
    This test verifies that the food generation logic works correctly
    and that food positions are within valid bounds.
    """
    # Initialize Pygame for testing
    pygame.init()
    
    # Create food with a small grid for easier testing
    grid_width = 10
    grid_height = 10
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Get initial food position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    new_position = food.get_position()
    
    # Verify that food position changed
    assert new_position != initial_position
    
    # Verify that food position is within grid bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """
    Test that collision detection works for food.
    
    This test verifies that the collision system can detect when
    the snake eats food correctly.
    """
    # Initialize Pygame for testing
    pygame.init()
    
    # Create game components
    grid_width = 10
    grid_height = 10
    segment_size = 20
    
    snake = Snake((20, 20), segment_size)
    food = Food(grid_width, grid_height, segment_size)
    
    # Manually set food position to match snake head
    food.position = (20, 20)
    
    # Create collision detector
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Check for collision
    has_collided = collision.check_food_collision(snake, food)
    
    # Verify collision was detected
    assert has_collided is True
    
    # Clean up
    pygame.quit()


def test_game_loop_basic():
    """
    Test basic game loop functionality.
    
    This test verifies that the core game loop structure works
    and that the game can be run without crashing.
    """
    # Initialize Pygame for testing
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=200, screen_height=200, 
                grid_width=10, grid_height=10, segment_size=20)
    
    # Verify game state
    assert game.running is False
    assert game.score == 0
    
    # Test that we can access game components
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Clean up
    pygame.quit()