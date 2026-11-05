"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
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
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_grow_pending')
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    assert food is not None
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')
    # Food position should be within grid bounds
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 20


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_grid_size')


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    initial_segments = snake.segments
    snake.move()
    # After moving, snake should have one more segment (head moved)
    assert len(snake.segments) == len(initial_segments)
    # Head should have moved one step in the current direction
    expected_head = (6, 5)  # Moving right
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake((5, 5))
    initial_length = len(snake.segments)
    snake.grow()
    snake.move()
    # After growing and moving, snake should be one segment longer
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food generates at a valid position."""
    food = Food((10, 10))
    initial_position = food.position
    food.generate_food()
    # Food should be generated at a new valid position
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10
    # Position may be the same or different, but must be valid
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection_none():
    """Test collision detection returns 'none' when no collision occurs."""
    snake = Snake((5, 5))
    food = Food((10, 10))
    collision = Collision((20, 20))
    result = collision.check_collision(snake, food)
    assert result == "none"


def test_collision_detection_food():
    """Test collision detection identifies when snake eats food."""
    snake = Snake((5, 5))
    food = Food((5, 5))  # Same position as snake head
    collision = Collision((20, 20))
    result = collision.check_collision(snake, food)
    assert result == "food"


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running game components."""
    # This test ensures all modules can be imported and used together
    try:
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        # Verify they can be instantiated without errors
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        # Verify core functionality exists
        assert hasattr(game, 'run_game')
        assert hasattr(snake, 'move')
        assert hasattr(food, 'generate_food')
        assert hasattr(collision, 'check_collision')
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")