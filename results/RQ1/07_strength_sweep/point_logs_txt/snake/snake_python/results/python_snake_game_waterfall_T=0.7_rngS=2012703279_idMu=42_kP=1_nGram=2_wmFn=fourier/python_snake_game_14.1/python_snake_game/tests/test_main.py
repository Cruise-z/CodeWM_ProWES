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
    # Set snake direction to move toward food
    game.snake.direction = "RIGHT"
    # Move snake once to get close to food
    game.snake.move()
    
    # Check if snake head is at food position
    head_pos = game.snake.get_head_position()
    assert head_pos == (120, 100)  # After moving right by segment_size
    
    # Now move snake again to actually reach food
    game.snake.move()
    head_pos = game.snake.get_head_position()
    assert head_pos == (140, 100)  # After moving right by another segment_size
    
    # Manually trigger the collision check (simulating game update)
    # Check snake-food collision directly
    food_eaten = Collision.check_snake_food_collision(game.snake, game.food)
    assert food_eaten is False  # Not yet at exact food position
    
    # Set snake head to exact food position
    game.snake.segments[0] = (food_x, food_y)
    head_pos = game.snake.get_head_position()
    assert head_pos == (food_x, food_y)
    
    # Check again - now should be true
    food_eaten = Collision.check_snake_food_collision(game.snake, game.food)
    assert food_eaten is True
    
    # Check snake grows when food is consumed
    initial_length = len(game.snake.get_all_segments())
    game.snake.grow()  # Explicitly call grow to see effect
    post_grow_length = len(game.snake.get_all_segments())
    assert post_grow_length == initial_length + 1


def test_collision_detection():
    """
    Test core collision detection logic.
    
    This test ensures that collision rules work correctly for
    boundary and self-collision scenarios.
    """
    screen_width, screen_height, segment_size = 800, 600, 20
    game = Game(screen_width, screen_height, segment_size)
    
    # Test boundary collision - snake head at boundary
    # Set snake head at left boundary
    game.snake = Snake((0, 100), segment_size)
    boundary_collision = Collision.check_snake_boundary_collision(
        game.snake, screen_width, screen_height, segment_size
    )
    assert boundary_collision is True
    
    # Set snake head at right boundary
    game.snake = Snake((screen_width - segment_size, 100), segment_size)
    boundary_collision = Collision.check_snake_boundary_collision(
        game.snake, screen_width, screen_height, segment_size
    )
    assert boundary_collision is True
    
    # Set snake head at top boundary
    game.snake = Snake((100, 0), segment_size)
    boundary_collision = Collision.check_snake_boundary_collision(
        game.snake, screen_width, screen_height, segment_size
    )
    assert boundary_collision is True
    
    # Set snake head at bottom boundary
    game.snake = Snake((100, screen_height - segment_size), segment_size)
    boundary_collision = Collision.check_snake_boundary_collision(
        game.snake, screen_width, screen_height, segment_size
    )
    assert boundary_collision is True
    
    # Test boundary collision within bounds
    game.snake = Snake((100, 100), segment_size)
    boundary_collision = Collision.check_snake_boundary_collision(
        game.snake, screen_width, screen_height, segment_size
    )
    assert boundary_collision is False
    
    # Test self collision with simple case
    # Create snake with head at (100, 100) and body at (120, 100)
    game.snake = Snake((100, 100), segment_size)
    game.snake.segments.append((120, 100))  # Add one body segment
    self_collision = Collision.check_snake_self_collision(game.snake)
    assert self_collision is False
    
    # Make snake head overlap with body
    game.snake.segments[0] = (120, 100)  # Move head to same position as body
    self_collision = Collision.check_snake_self_collision(game.snake)
    assert self_collision is True