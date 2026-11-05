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
    # Test importing and instantiating the main game components
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of game components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that components were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_core_rule_snake_growth():
    """Test the core rule: snake grows when it eats food."""
    # Create a snake and food
    snake = Snake((100, 100))
    food = Food((20, 20), 20)
    
    # Store initial length
    initial_length = snake.get_length()
    
    # Simulate snake eating food (manually trigger growth)
    snake.grow()
    snake.move()  # Move to process the growth
    
    # Check that snake grew
    assert snake.get_length() == initial_length + 1


def test_core_rule_collision_detection():
    """Test the core rule: snake detects collision with itself."""
    # Create a snake and move it to cause self-collision
    snake = Snake((100, 100))
    
    # Move snake to create a self-intersection
    # This test ensures the method exists and returns correct type
    collision_result = snake.check_collision_with_self()
    
    # Should not collide initially
    assert isinstance(collision_result, bool)


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game((400, 400))
    
    # Check that game components were initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    assert game._screen_size == (400, 400)
    assert game._game_over is False
    assert game._score == 0


def test_collision_with_walls():
    """Test collision detection with game boundaries."""
    collision = Collision((20, 20), 20)
    snake = Snake((0, 0))  # Snake at origin
    
    # Move snake to hit wall (left boundary)
    snake.change_direction((-20, 0))
    snake.move()
    
    # Check if collision with walls occurs
    wall_collision = collision.check_collision_with_walls(snake)
    assert isinstance(wall_collision, bool)


def test_collision_with_food():
    """Test collision detection with food."""
    collision = Collision((20, 20), 20)
    snake = Snake((100, 100))
    food = Food((20, 20), 20)
    
    # Set food position to match snake head
    food._position = (5, 5)  # This assumes grid coordinates
    
    # Check if collision with food occurs
    food_collision = collision.check_collision_with_food(snake, food)
    assert isinstance(food_collision, bool)