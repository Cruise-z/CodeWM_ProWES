"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the core domain logic
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main game components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the objects are properly created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement logic."""
    # Create a snake with a known initial position
    initial_position = [(5, 10), (4, 10), (3, 10)]  # Horizontal line
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.segments == initial_position
    assert snake.head == (5, 10)
    
    # Move the snake right (default direction)
    snake.move()
    
    # After moving, head should be at (6, 10) and tail should be removed
    expected_segments = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 10)
    
    # Move again
    snake.move()
    expected_segments = [(7, 10), (6, 10), (5, 10)]
    assert snake.segments == expected_segments
    assert snake.head == (7, 10)


def test_core_rule_food_generation():
    """Test a basic core rule: food generation logic."""
    # Create food with a small grid for easier testing
    food = Food(grid_width=10, grid_height=10)
    
    # Generate food multiple times and verify it's within bounds
    for _ in range(100):
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Position should have changed
        assert old_position != new_position
        
        # Position should be within grid bounds
        x, y = new_position
        assert 0 <= x < 10
        assert 0 <= y < 10


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection logic."""
    # Create a simple game setup
    game = Game(grid_width=10, grid_height=10)
    
    # Test no collision case
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "none"
    
    # Test food collision case
    # Place food at snake head position
    game._food._position = game._snake.head
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "food"
    
    # Reset food position
    game._food.generate_food()
    
    # Test wall collision case
    # Move snake to edge of grid
    game._snake._segments = [(9, 5)]  # Right edge
    game._snake._direction = (1, 0)   # Moving right
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "wall"
    
    # Test self collision case
    # Create a snake that will collide with itself
    game._snake._segments = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5)]
    game._snake._direction = (-1, 0)  # Moving left
    game._snake.move()  # Move to create self collision
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "self"


def test_game_state_access():
    """Test that game state can be accessed correctly."""
    game = Game()
    state = game.get_game_state()
    
    # Verify all expected keys are present
    expected_keys = {"snake_segments", "food_position", "score", "game_over"}
    assert set(state.keys()) == expected_keys
    
    # Verify initial values
    assert state["snake_segments"] == [(5, 10), (4, 10), (3, 10)]
    assert state["score"] == 0
    assert state["game_over"] is False
    assert len(state["food_position"]) == 2  # Should be tuple of (x, y)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Store initial state
    initial_segments = snake.segments[:]
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake()
    
    # Initial direction should be right
    assert snake._direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not work)
    snake.change_direction((0, 1))  # Trying to go down
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_game_reset():
    """Test game reset functionality."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake._segments = [(0, 0)]
    
    # Reset game
    game.reset_game()
    
    # Verify reset
    assert game._score == 0
    assert game._game_over is False
    assert game._snake.segments == [(5, 10), (4, 10), (3, 10)]
    assert len(game._food.position) == 2  # Food position exists


def test_main_function_import():
    """Test that main function can be imported without errors."""
    # This test ensures the main module can be imported
    # and doesn't have any syntax or import errors
    try:
        from Main import main
        # If we get here without exception, import worked
        assert callable(main)
    except ImportError:
        # If we can't import main, that's an issue
        assert False, "Failed to import main function from Main module"