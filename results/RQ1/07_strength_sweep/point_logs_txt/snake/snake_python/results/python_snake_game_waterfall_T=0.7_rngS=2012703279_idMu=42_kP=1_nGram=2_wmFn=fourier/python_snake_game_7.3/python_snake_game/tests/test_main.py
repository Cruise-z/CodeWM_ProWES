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
    Test that the main components can be imported and instantiated.
    
    This test verifies that the basic runtime wiring works as expected
    and that all core components can be imported and created without error.
    """
    # Test that we can create instances of all core components
    snake = Snake()
    food = Food(grid_width=20, grid_height=15)
    game = Game(grid_width=20, grid_height=15)
    
    # Verify basic properties work
    assert snake.head == (10, 10)
    assert food.position is not None
    assert game.score == 0
    assert game.game_over is False


def test_collision_with_food():
    """
    Test the collision detection with food.
    
    This test verifies that the collision system correctly identifies
    when the snake's head overlaps with food.
    """
    # Create a snake at position (5, 5)
    snake = Snake(initial_position=(5, 5))
    
    # Create food at the same position
    food = Food(grid_width=10, grid_height=10)
    food._position = (5, 5)  # Set food position directly for testing
    
    # Check collision - should be True
    assert Collision.check_collision_with_food(snake, food) is True
    
    # Move snake away from food
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Check collision again - should be False
    assert Collision.check_collision_with_food(snake, food) is False


def test_collision_with_self():
    """
    Test the collision detection with snake's own body.
    
    This test verifies that the collision system correctly identifies
    when the snake's head collides with its own body segments.
    """
    # Create a snake
    snake = Snake(initial_position=(5, 5))
    
    # Make the snake grow to have a body
    snake.grow()  # Now snake has 2 segments
    snake.grow()  # Now snake has 3 segments
    
    # Check collision with self - should be False initially
    assert Collision.check_collision_with_self(snake) is False
    
    # Move the snake so its head touches its body
    # We'll manually manipulate segments for this test
    original_segments = snake.segments
    # Set head to overlap with second segment
    snake._segments[0] = snake._segments[1]
    
    # Check collision with self - should be True
    assert Collision.check_collision_with_self(snake) is True


def test_collision_with_walls():
    """
    Test the collision detection with game boundaries.
    
    This test verifies that the collision system correctly identifies
    when the snake's head goes outside the game grid boundaries.
    """
    # Create a snake
    snake = Snake(initial_position=(5, 5))
    
    # Create a small grid
    grid_width, grid_height = 10, 10
    
    # Check collision with walls - should be False when snake is in bounds
    assert Collision.check_collision_with_walls(snake, grid_width, grid_height) is False
    
    # Move snake outside the grid (left boundary)
    snake._segments[0] = (-1, 5)
    assert Collision.check_collision_with_walls(snake, grid_width, grid_height) is True
    
    # Reset snake
    snake._segments[0] = (5, 5)
    
    # Move snake outside the grid (top boundary)
    snake._segments[0] = (5, -1)
    assert Collision.check_collision_with_walls(snake, grid_width, grid_height) is True
    
    # Reset snake
    snake._segments[0] = (5, 5)
    
    # Move snake outside the grid (right boundary)
    snake._segments[0] = (10, 5)
    assert Collision.check_collision_with_walls(snake, grid_width, grid_height) is True
    
    # Reset snake
    snake._segments[0] = (5, 5)
    
    # Move snake outside the grid (bottom boundary)
    snake._segments[0] = (5, 10)
    assert Collision.check_collision_with_walls(snake, grid_width, grid_height) is True