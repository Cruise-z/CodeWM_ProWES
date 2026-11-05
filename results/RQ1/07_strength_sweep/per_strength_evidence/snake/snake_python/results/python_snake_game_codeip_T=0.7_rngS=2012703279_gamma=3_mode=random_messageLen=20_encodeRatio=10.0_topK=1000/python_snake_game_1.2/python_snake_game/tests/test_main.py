"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_food_generation():
    """Test that food generation works correctly."""
    # Create a food instance
    food = Food(grid_width=10, grid_height=10)
    
    # Generate food and check it's within bounds
    food.generate_food()
    position = food.get_position()
    
    # Verify position is within grid bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_core_rule_snake_movement():
    """Test that snake movement logic works correctly."""
    # Create a snake instance
    snake = Snake(initial_position=(5, 5))
    
    # Record initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved one step in current direction (right by default)
    new_head = snake.get_head_position()
    assert new_head == (6, 5)  # Should have moved right by 1


def test_core_rule_collision_detection():
    """Test that collision detection works for food."""
    # Create game components
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    # Place food at snake's head position
    food._position = (5, 5)
    collision = Collision(grid_width=10, grid_height=10)
    
    # Check collision
    result = collision.check_collision(snake, food)
    
    # Should detect food collision
    assert result == "food"


def test_core_rule_wall_collision():
    """Test that collision detection works for wall collision."""
    # Create a snake at the edge
    snake = Snake(initial_position=(0, 5))
    # Change direction to move left
    snake.change_direction((-1, 0))
    food = Food(grid_width=10, grid_height=10)
    collision = Collision(grid_width=10, grid_height=10)
    
    # Move snake to hit wall
    snake.move()
    
    # Check collision
    result = collision.check_collision(snake, food)
    
    # Should detect wall collision
    assert result == "wall"


def test_core_rule_self_collision():
    """Test that collision detection works for self collision."""
    # Create a snake
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    collision = Collision(grid_width=10, grid_height=10)
    
    # Make snake grow and move to collide with itself
    snake.grow()
    snake.change_direction((0, 1))  # Move down
    snake.move()  # Move to create self-collision
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to create self-collision
    
    # Check collision
    result = collision.check_collision(snake, food)
    
    # Should detect self collision
    assert result == "self"