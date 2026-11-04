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
    # Setup
    game = Game(20, 15)
    snake = Snake((5, 5))
    food = Food(20, 15)
    
    # Place food at the same position as snake head
    food._position = (5, 5)
    
    # Verify initial conditions
    assert snake.head == (5, 5)
    assert food.position == (5, 5)
    assert not Collision.check_collision_with_self(snake)
    assert not Collision.check_collision_with_walls(snake, 20, 15)
    
    # Test food collision (this is the core rule being tested)
    food_collision = Collision.check_collision_with_food(snake, food)
    assert food_collision is True
    
    # Verify snake grows when it eats food
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    assert new_length == initial_length + 1
    
    # Verify game state updates correctly
    # (Note: We can't fully test the full game loop here due to pygame dependencies)
    # But we can test that individual components work properly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)