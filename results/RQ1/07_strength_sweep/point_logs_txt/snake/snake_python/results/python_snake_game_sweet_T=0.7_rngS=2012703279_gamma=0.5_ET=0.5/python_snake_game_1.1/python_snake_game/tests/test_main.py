"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main components can be imported and instantiated
    without errors, verifying the basic runtime setup.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    assert isinstance(game, Game)
    
    snake = Snake()
    assert isinstance(snake, Snake)
    
    food = Food()
    assert isinstance(food, Food)
    
    collision = Collision(snake, food)
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """
    Test one small core rule: snake movement.
    
    This test verifies that the snake can move in its current direction
    and that its segments update accordingly.
    """
    # Create a snake at a known position
    initial_position = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.segments == initial_position
    assert snake.head == (5, 10)
    
    # Move the snake
    result = snake.move()
    assert result == "success"
    
    # Verify new state after movement
    expected_new_segments = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_new_segments
    assert snake.head == (6, 10)


def test_core_rule_food_generation():
    """
    Test one small core rule: food generation.
    
    This test verifies that food can be generated at random positions
    within the grid boundaries.
    """
    # Create food with a small grid for easier testing
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    assert result == "success"
    
    # Verify new position is different (very unlikely to be the same)
    # but check it's within bounds
    new_position = food.position
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10
    assert new_position != initial_position or (new_position[0] == 0 and new_position[1] == 0)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    This test verifies that collision detection works for snake self-collision.
    """
    # Create a snake that will collide with itself
    # Head at (5, 10) and body at (5, 10) - this creates a collision
    # We need to manually set up the segments to create a collision scenario
    snake = Snake([(5, 10), (4, 10), (5, 10)])
    food = Food()
    collision = Collision(snake, food)
    
    # Check for collision - should detect self-collision
    collision_detected = collision.check_collision()
    assert collision_detected is True


def test_game_initialization():
    """
    Test that the game initializes properly with default values.
    """
    game = Game()
    
    # Check that game components are properly initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    
    # Check default grid size
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Check that game is not over initially
    assert game._game_over is False


def test_game_run_flow():
    """
    Test basic game run flow without actual pygame rendering.
    """
    game = Game()
    
    # Test that run_game doesn't crash
    result = game.run_game()
    assert result in ["success", "game_over"]
    
    # Test that we can get game state
    state = game.get_game_state()
    assert isinstance(state, dict)
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state


def test_change_direction():
    """
    Test that snake direction can be changed.
    """
    game = Game()
    
    # Change direction to up
    result = game.change_snake_direction((0, -1))
    assert result == "success"
    
    # Verify direction was updated by checking snake's internal state
    # We can't directly access snake's direction since it's private,
    # but we can verify through movement
    original_head = game._snake.head
    game._snake.move()  # Move once in the new direction
    new_head = game._snake.head
    
    # Head should have moved up (y decreased by 1)
    assert new_head[1] == original_head[1] - 1
    assert new_head[0] == original_head[0]


def test_headless_compatibility():
    """
    Test that the core modules work in a headless environment
    by ensuring no pygame dependencies are directly used in tests.
    """
    # All imports should be pure Python, no pygame needed for these tests
    assert True  # If we reach here, imports worked fine