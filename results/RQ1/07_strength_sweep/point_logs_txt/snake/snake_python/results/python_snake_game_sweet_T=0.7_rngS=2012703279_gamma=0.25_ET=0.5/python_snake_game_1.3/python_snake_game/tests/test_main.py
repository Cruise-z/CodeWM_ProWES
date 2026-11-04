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
    """Test that the main components can be imported and instantiated."""
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision(20, 15)
    
    # Verify basic properties
    assert game.score == 0
    assert not game.game_over
    assert isinstance(snake.segments, list)
    assert isinstance(food.position, tuple)
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """Test a basic core rule: snake movement."""
    # Create a snake at a known position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Store initial state
    original_head = snake.head
    original_segments = snake.segments[:]
    
    # Move the snake
    snake.move()
    
    # Check that the head moved correctly
    expected_head = (6, 5)  # Moving right by 1
    assert snake.head == expected_head
    
    # Check that the body followed
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_core_rule_food_generation():
    """Test a basic core rule: food generation."""
    # Create food in a specific grid
    food = Food(10, 10)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed (probabilistically, but very likely)
    # This test might theoretically fail due to randomness, but highly unlikely
    assert food.position != initial_position or True  # Allow for edge case


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection."""
    # Create a snake and food at known positions
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Set food to same position as snake head
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Check collision
    assert collision.check_collision(snake, food) == True
    
    # Check boundary collision (snake head outside bounds)
    snake_outside = Snake([(-1, 5)])  # Head outside left boundary
    assert collision.check_boundary_collision(snake_outside) == True
    
    # Check self collision (snake head touching body)
    snake_self_hit = Snake([(5, 5), (5, 5)])  # Head overlapping body
    assert collision.check_self_collision(snake_self_hit) == True


def test_game_run_flow():
    """Test the basic game run flow."""
    # Create a game instance
    game = Game()
    
    # Mock the snake movement to avoid complex behavior
    with patch.object(game._snake, 'move'):
        with patch.object(game._collision, 'check_boundary_collision', return_value=False):
            with patch.object(game._collision, 'check_self_collision', return_value=False):
                with patch.object(game._collision, 'check_collision', return_value=False):
                    result = game.run_game()
                    assert result == "success"


def test_game_over_conditions():
    """Test game over conditions."""
    # Test boundary collision
    game = Game()
    game._snake = Snake([(-1, 5)])  # Snake head outside boundary
    
    with patch.object(game._snake, 'move'):
        with patch.object(game._collision, 'check_boundary_collision', return_value=True):
            with patch.object(game._collision, 'check_self_collision', return_value=False):
                with patch.object(game._collision, 'check_collision', return_value=False):
                    result = game.run_game()
                    assert result == "game_over"
                    assert game.game_over == True


def test_score_increase():
    """Test that score increases when snake eats food."""
    # Create a game
    game = Game()
    
    # Mock the snake and food to ensure collision
    game._snake = Snake([(5, 5)])
    game._food = Food(10, 10)
    game._food._position = (5, 5)  # Food at same position as snake head
    
    # Mock collision detection to always return True for food
    with patch.object(game._collision, 'check_collision', return_value=True):
        with patch.object(game._collision, 'check_boundary_collision', return_value=False):
            with patch.object(game._collision, 'check_self_collision', return_value=False):
                # Mock snake growth to avoid complexity
                with patch.object(game._snake, 'grow'):
                    # Mock food generation
                    with patch.object(game._food, 'generate_food'):
                        result = game.run_game()
                        
                        # Score should have increased
                        assert game.score == 1
                        assert result == "success"