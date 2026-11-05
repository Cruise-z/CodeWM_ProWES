"""
Protocol-level test for the Snake Game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test verifies that we can create a Game instance and that
    the core components are properly initialized.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a game instance
    game = Game()
    
    # Verify that game components are properly initialized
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


def test_basic_collision_rule():
    """
    Test one small core rule: snake self-collision detection.
    
    This test verifies that the collision detection logic works correctly
    for when the snake collides with itself.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a snake at the center of the screen
    initial_position = (400, 300)
    snake = Snake(initial_position)
    
    # Move the snake in a way that will cause self-collision
    # First, move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Then move down
    snake.change_direction("DOWN")
    snake.move()
    
    # Then move left
    snake.change_direction("LEFT")
    snake.move()
    
    # Then move up - this should cause self-collision because
    # the head will be at the same position as a previous segment
    snake.change_direction("UP")
    snake.move()
    
    # Check if self-collision occurred
    assert snake.check_self_collision() is True
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """
    Test that food can be generated at random positions.
    
    This test ensures that the food generation logic works correctly
    and produces valid positions.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create food instance
    grid_width = 800
    grid_height = 600
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Get initial food position
    initial_position = food.get_position()
    
    # Randomize the position
    food.randomize_position()
    
    # Check that position is within valid range
    new_position = food.get_position()
    
    # Position should be within the grid bounds
    assert 0 <= new_position[0] <= grid_width - segment_size
    assert 0 <= new_position[1] <= grid_height - segment_size
    
    # Position should be aligned to grid segments
    assert new_position[0] % segment_size == 0
    assert new_position[1] % segment_size == 0
    
    # Clean up
    pygame.quit()


def test_wall_collision_detection():
    """
    Test that wall collision detection works correctly.
    
    This test ensures that the collision system detects when the snake
    hits the boundaries of the game area.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create a snake positioned at the top-left corner
    initial_position = (0, 0)
    snake = Snake(initial_position)
    
    # Set direction to move towards the wall
    snake.change_direction("UP")
    
    # Check if collision would happen before moving
    grid_width = 800
    grid_height = 600
    
    # Check wall collision - should return True since snake head
    # is at (0, 0) and moving up will take it out of bounds
    result = Collision.check_wall_collision(snake, grid_width, grid_height)
    assert result is True
    
    # Clean up
    pygame.quit()