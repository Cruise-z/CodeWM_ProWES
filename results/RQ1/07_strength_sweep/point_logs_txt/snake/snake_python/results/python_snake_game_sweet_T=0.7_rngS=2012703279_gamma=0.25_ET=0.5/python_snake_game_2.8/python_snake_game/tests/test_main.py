"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_food_generation():
    """Test that food generation works correctly."""
    # Create a food instance
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    assert food.position != initial_position
    
    # Position should be within grid bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_snake_movement():
    """Test that snake movement works correctly."""
    # Create a snake instance
    snake = Snake(initial_position=(5, 5))
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head position should have changed
    assert snake.head != initial_head
    
    # Check that the snake has the correct number of segments
    assert len(snake.segments) == 1
    
    # Check that the head moved in the correct direction (right by default)
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head


def test_core_rule_collision_detection():
    """Test that collision detection works correctly."""
    # Create game components
    collision = Collision(grid_width=10, grid_height=10)
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Test no collision case
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision case
    # Move snake to food position
    snake = Snake(initial_position=food.position)
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test wall collision case
    snake = Snake(initial_position=(-1, 5))
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision case
    snake = Snake(initial_position=(5, 5))
    snake.grow()  # Make snake longer
    snake.move()  # Move snake so head touches body
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(grid_width=15, grid_height=15)
    
    # Check that game components were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check grid dimensions
    assert game._grid_width == 15
    assert game._grid_height == 15
    
    # Check initial game state
    assert not game._game_over


def test_update_game_state():
    """Test the game state update logic."""
    game = Game()
    
    # Store initial state
    initial_snake_segments = game._snake.segments[:]
    initial_food_position = game._food.position
    
    # Update game state
    game._update_game_state()
    
    # Snake should have moved
    assert game._snake.segments != initial_snake_segments
    
    # Food position should remain the same (no collision in this test)
    assert game._food.position == initial_food_position
    
    # Game should not be over
    assert not game._game_over