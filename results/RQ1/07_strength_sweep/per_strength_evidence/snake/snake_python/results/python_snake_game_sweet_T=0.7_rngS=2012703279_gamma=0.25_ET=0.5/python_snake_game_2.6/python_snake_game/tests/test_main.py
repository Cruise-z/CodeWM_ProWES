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
    
    # Head should have moved one step to the right (default direction)
    expected_head = (6, 5)
    assert snake.head == expected_head
    
    # All segments should have shifted
    assert len(snake.segments) == 1
    assert snake.segments[0] == expected_head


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
    snake = Snake(initial_position=(-1, 5))  # Head outside left boundary
    result = collision.check_collision(snake, food)
    assert result == "wall"
    
    # Test self collision case
    snake = Snake(initial_position=(5, 5))
    # Make snake grow to create a self collision scenario
    snake.grow()
    snake.move()
    # Move snake back to head position to cause self collision
    snake.change_direction((0, 0))  # Reset direction to avoid moving further
    # Manually set segments to create self collision
    snake._segments = [(5, 5), (5, 5)]
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_game_run():
    """Test that the game can run without errors."""
    # Create a game instance
    game = Game()
    
    # Mock the update_game_state method to avoid pygame dependency
    with patch.object(game, '_update_game_state'):
        # Run the game
        result = game.run_game()
        
        # Should return a string status
        assert isinstance(result, str)
        assert result in ["Game over!", "Game completed successfully"]