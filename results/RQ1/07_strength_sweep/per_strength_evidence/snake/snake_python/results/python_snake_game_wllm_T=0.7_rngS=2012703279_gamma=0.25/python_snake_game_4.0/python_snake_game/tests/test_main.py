"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the game can be initialized without errors
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_core_rule_collision_detection():
    """Test a small core rule: collision detection between snake and food."""
    # Create game components with specific configurations
    game = Game(
        screen_size=(400, 400),
        grid_size=(20, 20),
        cell_size=20
    )
    
    # Access the components directly
    snake = game._snake
    food = game._food
    collision = game._collision
    
    # Set up a scenario where snake head is at the same position as food
    # This simulates a collision case
    food._position = (5, 5)
    snake._segments = [(5, 5)]  # Snake head at same position as food
    
    # Check that collision is detected
    assert collision.check_collision(snake, food) is True
    
    # Set up a scenario where snake head is NOT at the same position as food
    food._position = (10, 10)
    snake._segments = [(5, 5)]  # Snake head at different position
    
    # Check that no collision occurs
    assert collision.check_collision(snake, food) is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(10, 10))
    
    # Check initial state
    assert snake.head == (10, 10)
    assert snake.segments == [(10, 10)]
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (11, 10)
    assert snake.segments == [(11, 10)]
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (11, 11)
    assert snake.segments == [(11, 11), (11, 10)]


def test_food_generation():
    """Test food generation functionality."""
    food = Food(grid_size=(20, 20), cell_size=20)
    
    # Check that food has a position
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Store original position
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed (or could be the same, but valid)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20


def test_collision_with_walls():
    """Test wall collision detection."""
    collision = Collision(grid_size=(10, 10), cell_size=20)
    snake = Snake(initial_position=(0, 0))
    
    # Check that snake at origin collides with left wall
    assert collision.check_wall_collision(snake) is True
    
    # Move snake to valid position
    snake._segments = [(5, 5)]
    assert collision.check_wall_collision(snake) is False
    
    # Move snake outside right boundary
    snake._segments = [(10, 5)]
    assert collision.check_wall_collision(snake) is True
    
    # Move snake outside bottom boundary
    snake._segments = [(5, 10)]
    assert collision.check_wall_collision(snake) is True


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(5, 5))
    
    # No collision when snake is just a head
    assert snake.check_collision_with_self() is False
    
    # Add some segments
    snake._segments = [(5, 5), (5, 6), (5, 7)]
    assert snake.check_collision_with_self() is False
    
    # Make snake collide with itself
    snake._segments = [(5, 5), (5, 6), (5, 5)]  # Head collides with body
    assert snake.check_collision_with_self() is True