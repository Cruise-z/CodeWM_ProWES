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
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_grid_size')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    assert collision is not None


def test_snake_movement():
    """Test that the snake can move correctly."""
    snake = Snake((5, 5))
    initial_segments = snake.segments[:]
    
    snake.move()
    assert len(snake.segments) == 1
    assert snake.head == (6, 5)  # Should move right by default
    
    # Change direction and move again
    snake.change_direction((0, 1))  # Down
    snake.move()
    assert snake.head == (6, 6)  # Should move down


def test_snake_grow():
    """Test that the snake can grow when requested."""
    snake = Snake((5, 5))
    initial_length = len(snake.segments)
    
    snake.grow()
    snake.move()
    
    # Length should increase after growing
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food((10, 10))
    initial_position = food.position
    
    food.generate_food()
    # Position should change after generation
    assert food.position != initial_position


def test_wall_collision():
    """Test wall collision detection."""
    collision = Collision()
    snake = Snake((-1, 5))  # Head positioned at negative x
    
    # Should detect collision with left wall
    result = collision.check_wall_collision(snake, (20, 20))
    assert result is True
    
    # Move snake to valid position
    snake = Snake((5, 5))
    result = collision.check_wall_collision(snake, (20, 20))
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    collision = Collision()
    snake = Snake((5, 5))
    
    # Move snake to create self-collision
    snake.change_direction((1, 0))
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    snake.change_direction((-1, 0))
    snake.move()
    
    # This creates a self-intersection situation
    result = collision.check_self_collision(snake)
    assert result is True


def test_food_collision():
    """Test food collision detection."""
    collision = Collision()
    snake = Snake((5, 5))
    food = Food((10, 10))
    food._position = (5, 5)  # Place food where snake head is
    
    result = collision.check_food_collision(snake, food)
    assert result is True
    
    # Move food away
    food._position = (10, 10)
    result = collision.check_food_collision(snake, food)
    assert result is False


def test_game_run():
    """Test that the game can be run without errors."""
    # This test ensures the game can be instantiated and run
    # Note: This test doesn't actually run the game loop due to pygame dependency
    game = Game()
    assert game is not None
    assert hasattr(game, 'run_game')
    
    # Verify that the method exists and is callable
    assert callable(getattr(game, 'run_game'))