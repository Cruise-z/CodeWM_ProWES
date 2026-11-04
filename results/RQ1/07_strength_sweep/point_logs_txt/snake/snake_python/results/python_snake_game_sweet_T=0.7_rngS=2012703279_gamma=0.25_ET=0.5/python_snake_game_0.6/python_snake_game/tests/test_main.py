"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert len(snake.segments) > 0


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Collision is a static class, so no explicit initialization needed
    assert Collision is not None


def test_game_run():
    """Test that the game can run without errors."""
    game = Game()
    result = game.run_game()
    assert result == "success"


def test_snake_move():
    """Test that the snake can move successfully."""
    snake = Snake()
    initial_segments = snake.segments[:]
    result = snake.move()
    assert result == "success"
    # After moving, the head should have changed
    assert snake.segments != initial_segments


def test_snake_grow():
    """Test that the snake can grow successfully."""
    snake = Snake()
    initial_length = len(snake.segments)
    result = snake.grow()
    assert result == "success"
    # After growing, the length should have increased
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated successfully."""
    food = Food()
    initial_position = food.position
    result = food.generate_food()
    assert result == "success"
    # Position should have changed after generation
    assert food.position != initial_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a simple scenario where snake head is at food position
    snake = Snake([(5, 5)])  # Snake head at (5, 5)
    food = Food()
    food._position = (5, 5)  # Place food at same position
    
    # Check collision - should detect collision since head and food are at same position
    collision_detected = Collision.check_collision(snake, food)
    assert collision_detected is True


def test_game_reset():
    """Test that the game can be reset successfully."""
    game = Game()
    # Change some game state
    game._score = 10
    game._game_over = True
    
    result = game.reset_game()
    assert result == "success"
    assert game.score == 0
    assert game.game_over is False


def test_snake_direction_change():
    """Test that the snake direction can be changed successfully."""
    snake = Snake()
    initial_direction = snake._direction
    result = snake.change_direction((-1, 0))  # Change to left
    assert result == "success"
    # Direction should have changed
    assert snake._direction != initial_direction


def test_runtime_wiring():
    """Test basic runtime wiring - ensure all components can be imported and used together."""
    # This test ensures that the imports work correctly and components can interact
    game = Game()
    snake = Snake()
    food = Food()
    collision_result = Collision.check_collision(snake, food)
    
    # Basic functionality check
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision_result, bool)