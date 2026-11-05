"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import os

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the basic runtime components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """Test a small core rule: snake movement functionality."""
    # Create a snake at initial position
    snake = Snake((5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at a new position
    new_head = snake.head
    assert new_head != initial_head
    
    # Check that the movement was in the correct direction (default is right)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert new_head == expected_new_head


def test_core_rule_food_generation():
    """Test a small core rule: food generation functionality."""
    # Create food with specific grid size
    food = Food(10, 10)
    
    # Get initial food position
    initial_position = food.position
    
    # Regenerate food
    snake = Snake((0, 0))  # Create a snake at a known position
    food.regenerate_food(snake.segments)
    
    # Position should be different (or at least not the same as snake)
    new_position = food.position
    assert new_position != initial_position


def test_core_rule_collision_detection():
    """Test a small core rule: basic collision detection."""
    # Create game components
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Check food collision (should be false initially)
    assert not collision.check_food_collision(snake, food)
    
    # Place food at snake head position
    food._position = snake.head
    assert collision.check_food_collision(snake, food)


def test_game_initialization():
    """Test that Game initializes properly."""
    game = Game(15, 15)
    
    # Check that game components were initialized
    assert game._grid_width == 15
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over
    assert game._score == 0


def test_game_state_retrieval():
    """Test that game state can be retrieved correctly."""
    game = Game()
    state = game.get_game_state()
    
    # Check that all required keys are present
    assert "snake" in state
    assert "food" in state
    assert "score" in state
    assert "game_over" in state
    
    # Check initial values
    assert len(state["snake"]) == 1  # Snake should start with one segment
    assert state["score"] == 0
    assert not state["game_over"]


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((5, 5))
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased
    assert len(snake.segments) == initial_length + 1


def test_snake_direction_change():
    """Test that snake direction changes correctly."""
    snake = Snake((5, 5))
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to prevent 180-degree turn (should not change)
    snake.change_direction((0, 1))  # Opposite direction
    assert snake._direction == (0, -1)  # Should remain unchanged
    
    # Change to a valid direction
    snake.change_direction((1, 0))  # Right
    assert snake._direction == (1, 0)