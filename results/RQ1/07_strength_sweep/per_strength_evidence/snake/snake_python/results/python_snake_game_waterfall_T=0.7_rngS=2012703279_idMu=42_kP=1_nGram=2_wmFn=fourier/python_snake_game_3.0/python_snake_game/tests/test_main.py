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
    
    This test verifies that we can create instances of the core
    game components and that they can be initialized without errors.
    """
    # Initialize Pygame (required for some components)
    pygame.init()
    
    # Test that we can create a Game instance
    game = Game()
    
    # Verify that game components were initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state
    assert game.running is False
    assert game.score == 0
    
    # Test that we can create a Snake instance
    snake = Snake((100, 100))
    assert snake is not None
    assert len(snake.get_all_segments()) == 1
    
    # Test that we can create a Food instance
    food = Food(800, 600)
    assert food is not None
    assert food.get_position() is not None
    
    # Test that we can create a Collision instance
    collision = Collision()
    assert collision is not None
    
    # Clean up
    pygame.quit()


def test_core_rule_food_collision():
    """
    Test one small core rule: food collision detection.
    
    This test verifies that the collision detection between
    snake and food works correctly.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create game components with fixed positions for testing
    snake = Snake((20, 20))  # Snake head at (20, 20)
    food = Food(800, 600)    # Food at default position
    food.position = (20, 20)  # Set food to same position as snake head
    
    # Create collision instance
    collision = Collision()
    
    # Check if collision occurs when snake head is at food position
    result = collision.check_food_collision(snake, food)
    assert result is True
    
    # Change food position to different location
    food.position = (40, 40)
    
    # Check that no collision occurs now
    result = collision.check_food_collision(snake, food)
    assert result is False
    
    # Clean up
    pygame.quit()


def test_core_rule_boundary_collision():
    """
    Test one small core rule: boundary collision detection.
    
    This test verifies that the collision detection with game boundaries works.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create game with standard dimensions
    game = Game(800, 600)
    collision = Collision()
    
    # Test boundary collision when snake head goes beyond left boundary
    snake_left = Snake((-10, 100))
    result = collision.check_boundary_collision(snake_left, 800, 600)
    assert result is True
    
    # Test boundary collision when snake head goes beyond top boundary
    snake_top = Snake((100, -10))
    result = collision.check_boundary_collision(snake_top, 800, 600)
    assert result is True
    
    # Test boundary collision when snake head goes beyond right boundary
    snake_right = Snake((810, 100))
    result = collision.check_boundary_collision(snake_right, 800, 600)
    assert result is True
    
    # Test boundary collision when snake head goes beyond bottom boundary
    snake_bottom = Snake((100, 610))
    result = collision.check_boundary_collision(snake_bottom, 800, 600)
    assert result is True
    
    # Test that no collision occurs when snake head is inside boundaries
    snake_safe = Snake((400, 300))
    result = collision.check_boundary_collision(snake_safe, 800, 600)
    assert result is False
    
    # Clean up
    pygame.quit()


def test_core_rule_self_collision():
    """
    Test one small core rule: self collision detection.
    
    This test verifies that the collision detection with snake's own body works.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create snake with head at (100, 100) and body segments at (80, 100) and (60, 100)
    snake = Snake((100, 100))
    snake.segments.extend([(80, 100), (60, 100)])
    
    collision = Collision()
    
    # Check that no self collision when snake head doesn't hit body
    result = collision.check_self_collision(snake)
    assert result is False
    
    # Modify snake so head position matches body segment
    snake.segments[0] = (80, 100)  # Move head to overlap with first body segment
    
    # Check that self collision occurs now
    result = collision.check_self_collision(snake)
    assert result is True
    
    # Clean up
    pygame.quit()