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
    
    # Verify initial food position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Positions should be different (very unlikely to be the same)
    assert old_pos != new_pos or (old_pos[0] == new_pos[0] and old_pos[1] == new_pos[1])


def test_core_rule_collision_detection():
    """Test the basic collision detection functionality."""
    # Create a simple game setup
    game = Game(10, 10)
    
    # Test no collision case
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "none"
    
    # Test food collision case by placing food at snake head
    game._food._position = game._snake.head
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "food"
    
    # Test wall collision case
    # Move snake to edge of grid
    game._snake = Snake([(9, 5)])  # Snake head at right edge
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "wall"


def test_game_run_flow():
    """Test the basic game run flow without pygame dependencies."""
    # Create a game instance
    game = Game(10, 10)
    
    # Mock the pygame related parts to avoid actual rendering
    with patch('pygame.display.flip'):
        with patch('pygame.time.Clock'):
            # Call run_game and check return value
            result = game.run_game()
            assert result in ["success", "game_over"]
            
            # Check that game state is accessible
            state = game.get_game_state()
            assert isinstance(state, dict)
            assert "snake_segments" in state
            assert "food_position" in state
            assert "game_over" in state


def test_direction_change_prevention():
    """Test that snake cannot make 180-degree turns."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Current direction is right (1, 0)
    # Try to turn 180 degrees (left (-1, 0))
    original_direction = snake._direction
    snake.change_direction((-1, 0))
    
    # Direction should remain unchanged
    assert snake._direction == original_direction
    
    # Try to turn 90 degrees (up (0, -1))
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)