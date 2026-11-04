"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring a GUI.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake object can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.segments) > 0
    assert snake.head is not None


def test_food_initialization():
    """Test that the Food object can be initialized properly."""
    food = Food()
    assert food is not None
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision object can be initialized properly."""
    snake = Snake()
    food = Food()
    collision = Collision(snake, food)
    assert collision is not None


def test_game_run_success():
    """Test that the game can run successfully without errors."""
    game = Game()
    result = game.run_game()
    assert result == "success"


def test_snake_movement():
    """Test that the snake can move successfully."""
    snake = Snake()
    initial_segments = snake.segments[:]
    result = snake.move()
    assert result == "success"
    assert snake.segments != initial_segments


def test_snake_growth():
    """Test that the snake can grow successfully."""
    snake = Snake()
    initial_segments = snake.segments[:]
    result = snake.grow()
    assert result == "success"
    assert len(snake.segments) == len(initial_segments) + 1


def test_food_generation():
    """Test that food can be generated successfully."""
    food = Food()
    initial_position = food.position
    result = food.generate_food()
    assert result == "success"
    assert food.position != initial_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a snake at the same position as food
    snake = Snake([(5, 5)])
    food = Food()
    food._position = (5, 5)  # Set food position to match snake head
    
    collision = Collision(snake, food)
    assert collision.check_collision() is True


def test_self_collision_detection():
    """Test that self-collision detection works correctly."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (2, 5), (1, 5)])
    # Move it to make the head overlap with its body
    snake.change_direction((1, 0))  # Move right
    snake.move()  # This should cause self-collision
    
    food = Food()
    collision = Collision(snake, food)
    assert collision.check_self_collision() is True


def test_game_state():
    """Test that the game state can be retrieved correctly."""
    game = Game()
    state = game.get_game_state()
    assert isinstance(state, dict)
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state


def test_change_snake_direction():
    """Test that snake direction can be changed successfully."""
    game = Game()
    initial_direction = game._snake._direction
    result = game.change_snake_direction((-1, 0))
    assert result == "success"
    # Direction should have changed
    assert game._snake._direction != initial_direction


def test_runtime_wiring():
    """Test the basic runtime wiring of all components."""
    # This test verifies that all components can be imported and used together
    game = Game()
    
    # Verify all expected components are present and working
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Test that they can interact
    result = game.run_game()
    assert result in ["success", "game_over", "error"]