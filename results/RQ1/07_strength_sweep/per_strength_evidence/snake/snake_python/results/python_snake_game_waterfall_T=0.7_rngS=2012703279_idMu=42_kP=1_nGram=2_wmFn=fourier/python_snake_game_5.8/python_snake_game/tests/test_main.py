"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the Snake Game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated without errors."""
    # Test importing modules
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiating Game
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    assert hasattr(game, 'running')


def test_basic_collision_rule():
    """Test a basic collision rule: snake head should collide with food when at same position."""
    # Create snake at position (100, 100)
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=1)
    
    # Create food at same position
    food = Food(grid_width=40, grid_height=30, segment_size=20, screen_width=800, screen_height=600)
    food.position = (100, 100)
    
    # Check collision
    head = snake.get_head_position()
    food_pos = food.get_position()
    
    # Use Collision.check_collision_with_food to validate the rule
    collision_result = Collision.check_collision_with_food(head, food_pos, 20)
    
    # Verify collision detected
    assert collision_result is True, "Snake head should collide with food at same position"
    

def test_snake_movement_basic():
    """Test basic snake movement functionality."""
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Store initial positions
    initial_positions = snake.get_all_positions()
    
    # Move snake
    snake.move()
    
    # Check that positions shifted
    new_positions = snake.get_all_positions()
    
    # Basic validation - head moved, others followed
    assert len(initial_positions) == len(new_positions)
    assert initial_positions != new_positions
    
    # Check direction is preserved
    assert snake.direction == "RIGHT"
    

def test_food_generation():
    """Test that food can be generated at random positions."""
    # Create food instance
    food = Food(grid_width=40, grid_height=30, segment_size=20, screen_width=800, screen_height=600)
    
    # Store initial position
    initial_pos = food.get_position()
    
    # Generate new position
    food.randomize_position()
    new_pos = food.get_position()
    
    # Position should have changed (though technically could be same)
    # Just verify the method executes without error
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2
    assert isinstance(new_pos[0], int)
    assert isinstance(new_pos[1], int)