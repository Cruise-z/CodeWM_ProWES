"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It verifies that the game can be instantiated and runs without errors,
and that the core collision rules are properly implemented.
"""

import pytest
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    assert game.grid_width == 20
    assert game.grid_height == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.game_over is False
    assert game.score == 0


def test_game_run_without_errors():
    """Test that the game can run without throwing exceptions."""
    game = Game()
    
    # Mock the collision check to avoid complex mocking
    with patch.object(game.collision, 'check_collision', return_value="none"):
        result = game.run_game()
        
        assert result is None
        assert game.game_over is False


def test_game_over_conditions():
    """Test that the game properly detects game over conditions."""
    game = Game()
    
    # Test wall collision
    with patch.object(game.snake, 'get_head_position', return_value=(20, 10)):
        with patch.object(game.snake, 'check_collision_with_self', return_value=False):
            with patch.object(game.collision, 'check_collision', return_value="wall"):
                result = game.run_game()
                
                assert result == "Game Over"
                assert game.game_over is True
    
    # Reset game state
    game = Game()
    
    # Test self collision
    with patch.object(game.snake, 'get_head_position', return_value=(10, 10)):
        with patch.object(game.snake, 'check_collision_with_self', return_value=True):
            with patch.object(game.collision, 'check_collision', return_value="self"):
                result = game.run_game()
                
                assert result == "Game Over"
                assert game.game_over is True


def test_food_eating_and_growth():
    """Test that the snake grows when it eats food."""
    game = Game()
    
    # Store original snake body
    original_body = game.snake.get_body_positions()
    original_length = len(original_body)
    
    # Mock collision to return "food" to trigger growth
    with patch.object(game.snake, 'get_head_position', return_value=game.food.get_position()):
        with patch.object(game.snake, 'check_collision_with_self', return_value=False):
            with patch.object(game.collision, 'check_collision', return_value="food"):
                result = game.run_game()
                
                # Verify game continues running
                assert result is None
                # Verify score increased
                assert game.score == 1
                # Verify snake grew
                new_body = game.snake.get_body_positions()
                assert len(new_body) == original_length + 1


def test_get_game_state():
    """Test that the game state can be retrieved correctly."""
    game = Game()
    
    state = game.get_game_state()
    
    assert "snake_body" in state
    assert "food_position" in state
    assert "score" in state
    assert "game_over" in state
    
    assert isinstance(state["snake_body"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["score"], int)
    assert isinstance(state["game_over"], bool)


def test_change_snake_direction():
    """Test that the snake direction can be changed."""
    game = Game()
    
    # Store original direction
    original_direction = game.snake.direction
    
    # Change direction
    new_direction = (-1, 0)  # Left
    game.change_snake_direction(new_direction)
    
    # Verify direction was updated
    assert game.snake.direction == new_direction
    
    # Try to change to opposite direction (should be blocked)
    game.change_snake_direction((1, 0))  # Right
    # Direction should remain unchanged
    assert game.snake.direction == new_direction


def test_collision_detection():
    """Test core collision detection logic."""
    collision = Collision(20, 20)
    
    # Create a snake and food for testing
    snake = Snake([(10, 10), (9, 10), (8, 10)])
    food = Food(20, 20)
    
    # Test no collision
    with patch.object(snake, 'get_head_position', return_value=(11, 10)):
        with patch.object(snake, 'check_collision_with_self', return_value=False):
            result = collision.check_collision(snake, food)
            assert result == "none"
    
    # Test wall collision
    with patch.object(snake, 'get_head_position', return_value=(-1, 10)):
        with patch.object(snake, 'check_collision_with_self', return_value=False):
            result = collision.check_collision(snake, food)
            assert result == "wall"
    
    # Test self collision
    with patch.object(snake, 'get_head_position', return_value=(10, 10)):
        with patch.object(snake, 'check_collision_with_self', return_value=True):
            result = collision.check_collision(snake, food)
            assert result == "self"
    
    # Test food collision
    with patch.object(snake, 'get_head_position', return_value=food.get_position()):
        with patch.object(snake, 'check_collision_with_self', return_value=False):
            result = collision.check_collision(snake, food)
            assert result == "food"