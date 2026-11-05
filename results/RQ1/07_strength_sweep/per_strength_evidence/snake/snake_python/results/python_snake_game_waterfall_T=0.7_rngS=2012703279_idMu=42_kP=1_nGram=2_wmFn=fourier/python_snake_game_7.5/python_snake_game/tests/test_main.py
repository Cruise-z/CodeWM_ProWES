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
    # Test that we can import and instantiate the main components
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    
    # Verify basic properties are accessible
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    assert hasattr(snake, 'head')
    assert hasattr(food, 'position')
    
    # Verify initial state
    assert not game.game_over
    assert game.score == 0
    assert snake.direction == (1, 0)  # Default direction is right


def test_collision_detection():
    """
    Test one small core rule: collision with food.
    
    This test validates the collision detection logic for food consumption,
    ensuring the snake grows when it eats food.
    """
    # Setup game components
    snake = Snake((5, 5))
    food = Food(20, 15)
    food._position = (5, 5)  # Place food at snake head position
    
    # Check collision with food
    assert Collision.check_collision_with_food(snake, food) is True
    
    # Check that snake grows when it eats food
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    assert new_length == initial_length + 1
    
    # Check that food generates a new position
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position should be different (though not guaranteed, it's highly likely)
    # We're mainly ensuring the method executes without error
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert all(isinstance(coord, int) for coord in new_position)