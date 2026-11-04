"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

# Import the modules that are part of the protocol
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision(20, 15)
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake with a known initial position
    initial_position = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_position)
    
    # Verify initial position
    assert snake.segments == initial_position
    assert snake.head == (5, 10)
    
    # Move the snake and verify new position
    snake.move()
    expected_new_position = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_new_position
    
    # Change direction and move again
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    expected_new_position2 = [(5, 10), (6, 10), (5, 10)]
    assert snake.segments == expected_new_position2


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with a specific grid size
    food = Food(10, 10)
    
    # Verify initial food position is within grid bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's still within bounds
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    assert 0 <= new_pos[0] < 10
    assert 0 <= new_pos[1] < 10
    # It's possible but unlikely that the new position equals the old one
    # So we don't assert they're different


def test_core_rule_collision_detection():
    """Test the basic collision detection functionality."""
    # Create components for collision testing
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    food = Food(10, 10)
    # Place food at a known location
    food._position = (5, 5)  # Directly set for testing
    collision = Collision(10, 10)
    
    # Test food collision
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test self collision (head at position 0,0)
    snake_self_collision = Snake([(0, 0), (1, 0), (2, 0)])
    snake_self_collision._segments[0] = (1, 0)  # Make head collide with body
    result = collision.check_collision(snake_self_collision, food)
    assert result == "self"
    
    # Test wall collision (head outside grid)
    snake_wall = Snake([(0, 0), (0, 1), (0, 2)])
    snake_wall._segments[0] = (-1, 0)  # Move head outside left edge
    result = collision.check_collision(snake_wall, food)
    assert result == "wall"
    
    # Test no collision case
    snake_normal = Snake([(5, 5), (4, 5), (3, 5)])
    food._position = (9, 9)  # Place food away from snake
    result = collision.check_collision(snake_normal, food)
    assert result == "none"


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    
    # Check default values
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._game_over is False


def test_game_run():
    """Test that the game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    # Should return either "success" or "game_over"
    assert result in ["success", "game_over"]


def test_game_state():
    """Test getting the game state."""
    game = Game()
    
    state = game.get_game_state()
    
    # Check that the state contains expected keys
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    
    # Check types
    assert isinstance(state["snake_segments"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["game_over"], bool)


def test_change_snake_direction():
    """Test changing the snake direction."""
    game = Game()
    
    # Change direction to up
    game.change_snake_direction((0, -1))
    
    # Verify the direction was changed (we can't directly access _direction,
    # but we can test through movement behavior)
    initial_head = game._snake.head
    game._snake.move()
    new_head = game._snake.head
    
    # Head should have moved up (y decreased by 1)
    assert new_head[1] == initial_head[1] - 1
    assert new_head[0] == initial_head[0]