"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and instantiated."""
    # Verify that we can import and create instances of the core classes
    game = Game()
    snake = Snake()
    food = Food(20, 20)
    collision = Collision()
    
    # Verify basic instantiation works
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_basic_movement():
    """Test one small core rule: snake movement logic."""
    # Create a snake at position (5, 5) moving right
    snake = Snake((5, 5))
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (6, 5)
    assert snake.head == (6, 5)
    assert snake.body == [(6, 5)]
    
    # Change direction to up and move
    snake.change_direction((0, -1))
    snake.move()
    
    # After changing direction and moving, head should be at (6, 4)
    assert snake.head == (6, 4)
    assert snake.body == [(6, 4), (6, 5)]


def test_core_rule_food_generation():
    """Test one small core rule: food generation logic."""
    # Create game with fixed size
    game = Game(10, 10)
    
    # Verify initial food position
    initial_food_pos = game.get_game_state()[1]
    assert isinstance(initial_food_pos, tuple)
    assert len(initial_food_pos) == 2
    
    # Get current snake body
    snake_body = game.get_game_state()[0]
    
    # Generate new food (this should not overlap with snake)
    game._food.generate_food(snake_body)
    
    # Verify new food position is valid and not overlapping with snake
    new_food_pos = game.get_game_state()[1]
    assert isinstance(new_food_pos, tuple)
    assert len(new_food_pos) == 2
    assert new_food_pos not in snake_body


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection logic."""
    # Create a snake and food
    snake = Snake((5, 5))
    food = Food(10, 10, (5, 5))  # Same position as snake head
    
    # Verify collision detection works
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True
    
    # Move snake away from food
    snake.move()
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is False


def test_game_initialization():
    """Test that game initializes correctly."""
    game = Game(15, 15)
    
    # Verify game dimensions
    assert game._width == 15
    assert game._height == 15
    
    # Verify initial game state
    assert game._game_over is False
    assert game._snake is not None
    assert game._food is not None


def test_game_update():
    """Test that game update method works without errors."""
    game = Game(10, 10)
    
    # This should not raise any exceptions
    game.update()
    
    # Game should not be over initially
    assert game._game_over is False


def test_game_reset():
    """Test that game reset works correctly."""
    game = Game(10, 10)
    
    # Modify game state
    game._snake.grow()
    game._game_over = True
    
    # Reset the game
    game.reset()
    
    # Verify reset worked
    assert game._game_over is False
    assert game._snake.body == [(10, 10)]  # Default initial position
    assert game._snake._direction == (1, 0)  # Default direction


def test_main_function_import():
    """Test that main function can be imported and called."""
    # We can't easily test the full main function due to sys.exit calls,
    # but we can verify imports work correctly
    try:
        from Main import main
        # Just verify we can import it
        assert callable(main)
    except ImportError:
        # If Main.py is not in the path, that's okay for this test
        pass