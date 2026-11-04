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


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    assert snake is not None
    assert len(snake.get_body()) == 3
    assert snake.get_head() == (100, 100)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(screen_width=800, screen_height=600, grid_size=20)
    assert food is not None
    assert food.is_eaten() is False
    assert food.get_position() is not None


def test_collision_detection():
    """Test the basic collision detection functionality."""
    # Test no collision
    snake_body = [(100, 100), (80, 100), (60, 100)]
    food_position = (200, 200)
    collision_result = Collision.check_collision(
        snake_body, food_position, 800, 600, 20
    )
    assert collision_result == "none"

    # Test food collision
    food_position = (100, 100)
    collision_result = Collision.check_collision(
        snake_body, food_position, 800, 600, 20
    )
    assert collision_result == "food"

    # Test wall collision
    snake_body = [(-20, 100), (0, 100), (20, 100)]
    collision_result = Collision.check_collision(
        snake_body, food_position, 800, 600, 20
    )
    assert collision_result == "wall"


def test_game_run_method():
    """Test that the game run method can be called without errors."""
    # This is a basic smoke test - we don't actually run the game loop
    # but verify that the method exists and doesn't throw immediate errors
    game = Game()
    assert hasattr(game, 'run_game')
    
    # We can't easily test the full run_game behavior without a GUI,
    # but we can at least ensure it's callable
    try:
        # Just check the method exists and is callable
        run_method = getattr(game, 'run_game')
        assert callable(run_method)
    except AttributeError:
        assert False, "run_game method does not exist"


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    initial_body = snake.get_body()
    
    # Move the snake
    snake.move()
    new_body = snake.get_body()
    
    # Check that the body has moved
    assert len(new_body) == 3
    assert new_body[0] == (120, 100)  # Head should have moved right


def test_food_generation():
    """Test that food can be generated."""
    food = Food(screen_width=800, screen_height=600, grid_size=20)
    original_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    new_position = food.get_position()
    
    # Position should have changed
    assert new_position != original_position


def test_snake_growth():
    """Test that the snake can grow."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    initial_length = len(snake.get_body())
    
    # Grow the snake
    snake.grow()
    snake.move()  # Move to trigger growth
    
    # Length should have increased
    new_length = len(snake.get_body())
    assert new_length == initial_length + 1


def test_reset_functionality():
    """Test that game reset works correctly."""
    game = Game()
    
    # Change some state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # State should be reset
    assert game._score == 0
    assert game._game_over is False
    assert len(game._snake.get_body()) == 3