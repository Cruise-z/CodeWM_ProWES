"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main components can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    
    # Verify that the game can be initialized with default values
    assert game is not None
    assert snake is not None
    assert food is not None
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_cell_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_core_rule_collision_detection() -> None:
    """
    Test one small core rule: collision detection between snake and food.
    
    This test verifies that the collision detection logic works correctly
    for the most basic game interaction.
    """
    # Create a simple test case
    snake = Snake((0, 0))  # Snake at origin
    food = Food((10, 10))  # Grid size 10x10
    food._position = (0, 0)  # Place food at snake head position
    
    # Test collision detection
    collision_result = Collision.check_collision(snake, food, (10, 10))
    
    # Verify that food collision is detected
    assert collision_result["food_collision"] is True
    
    # Verify that other collisions are false
    assert collision_result["head_collision"] is False
    assert collision_result["wall_collision"] is False
    
    # Test that no collision occurs when food is elsewhere
    food._position = (5, 5)
    collision_result = Collision.check_collision(snake, food, (10, 10))
    
    assert collision_result["food_collision"] is False
    assert collision_result["head_collision"] is False
    assert collision_result["wall_collision"] is False


def test_snake_growth() -> None:
    """
    Test that snake grows when it eats food.
    
    This is a simple test of the core game mechanic.
    """
    # Create snake and food
    snake = Snake((0, 0))
    food = Food((10, 10))
    
    # Initially snake should have only one segment
    initial_body = snake.get_body()
    assert len(initial_body) == 1
    
    # Simulate eating food by growing the snake
    snake.grow()
    
    # After growth, snake should have two segments
    body_after_grow = snake.get_body()
    assert len(body_after_grow) == 2
    
    # Move the snake to see if it maintains length
    snake.move()
    body_after_move = snake.get_body()
    assert len(body_after_move) == 2  # Should maintain length after move
    
    # Grow again
    snake.grow()
    body_after_second_grow = snake.get_body()
    assert len(body_after_second_grow) == 3


def test_game_reset() -> None:
    """
    Test that the game can be reset properly.
    """
    # Create game instance
    game = Game((10, 10), (50, 50), 20)
    
    # Modify game state
    game._score = 100
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # Verify that game state is reset
    assert game.get_score() == 0
    assert game._game_over is False
    
    # Verify that snake and food are reset
    snake_body = game._snake.get_body()
    assert len(snake_body) == 1
    assert snake_body[0] == (50, 50)  # Initial position
    
    # Food should be at a new position (different from previous)
    food_position = game._food.get_position()
    assert isinstance(food_position, tuple)
    assert len(food_position) == 2