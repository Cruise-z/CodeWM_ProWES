"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by creating instances
    of all core components and ensuring they can be initialized without error.
    """
    # Test that we can import and instantiate the main components
    game = Game()
    
    # Verify game components were created
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    
    # Verify game state
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert game.running is False
    assert game.score == 0


def test_core_rule_snake_growth():
    """
    Test the core rule that snake grows when it eats food.
    
    This test directly validates the collision and growth mechanism
    by simulating a food-eating scenario.
    """
    # Create game components with known sizes
    screen_width, screen_height, segment_size = 800, 600, 20
    game = Game(screen_width, screen_height, segment_size)
    
    # Set initial snake position to a known location
    initial_snake_pos = (100, 100)
    game.snake = Snake(initial_snake_pos, segment_size)
    
    # Set food to a position where snake can eat it
    food_x, food_y = 100, 100
    game.food = Food(screen_width, screen_height, segment_size)
    # Directly set food position for predictable test
    game.food.position = (food_x, food_y)
    
    # Verify initial conditions
    initial_length = len(game.snake.get_all_segments())
    assert initial_length == 1
    
    # Simulate snake moving to food position
    # Set snake direction to match food position
    game.snake.direction = "RIGHT"
    # Move snake once to reach food
    game.snake.move()
    
    # Check if collision occurs
    food_collision = Collision.check_snake_food_collision(game.snake, game.food)
    assert food_collision is True
    
    # Check snake before growth
    segments_before = game.snake.get_all_segments()
    length_before = len(segments_before)
    
    # Trigger the growth mechanism
    game.snake.grow()
    
    # Check snake after growth
    segments_after = game.snake.get_all_segments()
    length_after = len(segments_after)
    
    # Verify growth occurred
    assert length_after == length_before + 1
    
    # Ensure snake head moved to food position
    head_after_grow = game.snake.get_head_position()
    assert head_after_grow == (food_x, food_y)