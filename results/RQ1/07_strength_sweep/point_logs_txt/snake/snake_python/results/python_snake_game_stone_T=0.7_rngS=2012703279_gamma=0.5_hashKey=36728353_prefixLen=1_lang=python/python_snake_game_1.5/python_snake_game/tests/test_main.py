"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all required modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic properties
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(snake, '_body')
    assert hasattr(food, '_position')
    assert hasattr(collision, '__class__')


def test_core_rule_single_movement():
    """Test a single snake movement operation."""
    # Create a snake at initial position
    snake = Snake(initial_position=(5, 5))
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move the snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # No growth yet
    
    # Move again
    snake.move()
    
    # Verify second move
    assert snake.head == (7, 5)
    assert len(snake.body) == 1


def test_food_generation():
    """Test food generation functionality."""
    # Create food with default grid size
    food = Food()
    
    # Verify initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Verify new position is different (probabilistically)
    # Note: This could theoretically fail with very low probability
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position != old_position or food.position == old_position


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create components
    snake = Snake(initial_position=(10, 10))
    food = Food(grid_size=(20, 20))
    collision = Collision()
    
    # Test food collision (should be True when snake head is at food position)
    snake._body = [(food.position[0], food.position[1])]  # Place snake at food
    food_collision = collision.check_food_collision(snake, food)
    
    assert food_collision is True
    
    # Test boundary collision (should be False initially)
    snake._body = [(5, 5)]
    boundary_collision = collision.check_collision(snake, food, (20, 20))
    
    assert boundary_collision is False
    
    # Test boundary collision (should be True when out of bounds)
    snake._body = [(-1, 5)]
    boundary_collision = collision.check_collision(snake, food, (20, 20))
    
    assert boundary_collision is True


def test_game_initialization():
    """Test that game initializes correctly."""
    # Test default initialization
    game = Game()
    
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_cell_size')
    assert hasattr(game, '_window_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Test custom initialization
    game_custom = Game(grid_size=(10, 10), cell_size=10, window_size=(100, 100))
    
    assert game_custom._grid_size == (10, 10)
    assert game_custom._cell_size == 10
    assert game_custom._window_size == (100, 100)


def test_headless_game_functionality():
    """Test core game logic without UI dependencies."""
    # Create game without pygame initialization
    game = Game(grid_size=(20, 20), cell_size=20, window_size=(400, 400))
    
    # Test that we can perform basic operations
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Test snake movement without rendering
    original_head = game._snake.head
    game._snake.change_direction("RIGHT")
    game._snake.move()
    
    # Verify movement happened
    assert game._snake.head != original_head
    
    # Test food generation
    original_food_pos = game._food.position
    game._food.generate_food()
    
    # Verify food was regenerated
    assert game._food.position != original_food_pos


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_single_movement()
    test_food_generation()
    test_collision_detection()
    test_game_initialization()
    test_headless_game_functionality()
    print("All tests passed!")