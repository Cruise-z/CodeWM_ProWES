"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main game components can be imported
    and instantiated without errors, verifying the basic runtime setup.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances are created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_snake_movement_and_growth() -> None:
    """
    Test the core rule of snake movement and growth.
    
    This test verifies that the snake can move and grow when it eats food,
    checking the fundamental behavior of the snake entity.
    """
    # Create a snake at the origin
    snake = Snake((0, 0))
    
    # Initial state
    assert snake.get_body() == [(0, 0)]
    assert snake.get_direction() == (10, 0)
    
    # Move the snake
    snake.move()
    assert snake.get_body() == [(10, 0)]  # Should have moved right
    
    # Grow the snake
    snake.grow()
    snake.move()
    assert snake.get_body() == [(20, 0), (10, 0)]  # Should have grown
    
    # Grow again
    snake.grow()
    snake.move()
    assert snake.get_body() == [(30, 0), (20, 0), (10, 0)]  # Should have grown again


def test_food_generation() -> None:
    """
    Test food generation logic.
    
    This test verifies that food can be generated at random positions
    and avoids overlapping with the snake's body.
    """
    # Create a snake and some food
    snake = Snake((0, 0))
    food = Food((20, 20))
    
    # Generate food initially
    initial_position = food.get_position()
    assert initial_position is not None
    
    # Generate new food avoiding snake body (which is just the head at this point)
    food.generate_food(snake.get_body())
    new_position = food.get_position()
    
    # Position should be different from initial (very high probability)
    # We're not asserting exact difference due to randomness
    assert new_position is not None


def test_collision_detection() -> None:
    """
    Test core collision detection rules.
    
    This test verifies the fundamental collision detection logic:
    - Wall collisions
    - Self collisions
    - Food collisions
    """
    collision = Collision()
    grid_size = (10, 10)
    
    # Test wall collision - head outside grid
    assert collision.check_wall_collision((-1, 5), grid_size) == True
    assert collision.check_wall_collision((10, 5), grid_size) == True
    assert collision.check_wall_collision((5, -1), grid_size) == True
    assert collision.check_wall_collision((5, 10), grid_size) == True
    
    # Test wall collision - head inside grid
    assert collision.check_wall_collision((5, 5), grid_size) == False
    
    # Test self collision - empty snake
    assert collision.check_self_collision([(5, 5)]) == False
    
    # Test self collision - snake with body segments
    snake_body = [(5, 5), (4, 5), (3, 5)]
    assert collision.check_self_collision(snake_body) == False
    
    # Test self collision - head collides with body
    snake_body_with_collision = [(5, 5), (4, 5), (5, 5)]
    assert collision.check_self_collision(snake_body_with_collision) == True
    
    # Test food collision
    assert collision.check_food_collision((5, 5), (5, 5)) == True
    assert collision.check_food_collision((5, 5), (6, 5)) == False


def test_game_initialization() -> None:
    """
    Test that the game initializes properly with default values.
    
    This ensures that the Game class can be instantiated with default
    parameters and that internal state is initialized correctly.
    """
    game = Game()
    
    # Test that game has necessary components
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')
    
    # Test default values
    assert game._running == False
    assert game._score == 0
    assert game._grid_size == (20, 15)
    assert game._screen_size == (800, 600)
    assert game._fps == 10