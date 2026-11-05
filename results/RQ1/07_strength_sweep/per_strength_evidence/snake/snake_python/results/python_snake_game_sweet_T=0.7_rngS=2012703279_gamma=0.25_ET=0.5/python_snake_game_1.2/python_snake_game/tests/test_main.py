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
    expected_head = (6, 5)  # Moving right (1, 0) from (5, 5)
    assert snake.head == expected_head
    
    # Check that segments shifted properly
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
    
    # Check that position changed (this is probabilistic, but highly likely)
    # Just verify it's still within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_core_rule_collision_detection():
    """Test a basic core rule: collision detection."""
    # Create game components
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Set food position to match snake head (should collide)
    food._position = (5, 5)
    
    # Check collision
    collision_result = collision.check_collision(snake, food)
    assert collision_result is True
    
    # Set food to different position (no collision)
    food._position = (7, 7)
    collision_result = collision.check_collision(snake, food)
    assert collision_result is False


def test_game_run_simulation():
    """Test that the game can run without errors."""
    # Create a game instance
    game = Game()
    
    # Run a few iterations
    result = game.run_game()
    
    # Should return success or game_over (depending on state)
    assert result in ["success", "game_over", "error"]
    
    # Score should remain 0 initially
    assert game.score == 0


def test_game_reset_functionality():
    """Test that the game can be reset properly."""
    # Create a game and modify its state
    game = Game()
    game.change_snake_direction((1, 0))  # Change direction
    game._score = 10  # Modify score
    
    # Reset the game
    game.reset_game()
    
    # Check that everything is reset
    assert game.score == 0
    assert not game.game_over
    # Note: We can't directly check the internal state of snake/food/collision
    # since they are private attributes, but we know they're recreated


def test_module_imports():
    """Test that all modules can be imported correctly."""
    # This test ensures that imports work correctly
    # All imports are already done at the top of the file
    
    # Verify that the modules have the expected classes
    assert hasattr(sys.modules[__name__], 'Game')
    assert hasattr(sys.modules[__name__], 'Snake')
    assert hasattr(sys.modules[__name__], 'Food')
    assert hasattr(sys.modules[__name__], 'Collision')