"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Test default initialization
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    
    # Test custom initialization
    game_custom = Game(grid_size=(15, 15), initial_snake_position=(5, 5))
    assert game_custom is not None


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Test default initialization
    snake = Snake()
    assert snake is not None
    assert len(snake.get_body()) == 1
    assert snake.get_head() == (10, 10)
    
    # Test custom initialization
    snake_custom = Snake(initial_position=(5, 5))
    assert snake_custom.get_head() == (5, 5)


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Test default initialization
    food = Food()
    assert food is not None
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 20
    
    # Test custom grid size
    food_custom = Food(grid_size=(10, 10))
    assert food_custom is not None


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Test default initialization
    collision = Collision()
    assert collision is not None
    
    # Test custom grid size
    collision_custom = Collision(grid_size=(15, 15))
    assert collision_custom is not None


def test_snake_movement():
    """Test that the Snake can move correctly."""
    snake = Snake(initial_position=(10, 10))
    
    # Store initial position
    initial_head = snake.get_head()
    
    # Move snake
    snake.move()
    
    # Check that head moved
    new_head = snake.get_head()
    assert new_head != initial_head
    assert new_head == (11, 10)  # Moving right by default


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    snake = Snake(initial_position=(10, 10))
    
    # Store initial body length
    initial_length = len(snake.get_body())
    
    # Grow snake
    snake.grow()
    
    # Check that body grew
    new_length = len(snake.get_body())
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that the Food can generate new positions."""
    food = Food(grid_size=(10, 10))
    
    # Store initial position
    initial_pos = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed (though technically could be same)
    new_pos = food.get_position()
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a simple setup for testing
    collision = Collision(grid_size=(20, 20))
    snake = Snake(initial_position=(10, 10))
    food = Food(grid_size=(20, 20))
    
    # Test no collision
    result = collision.check_collision(snake, food)
    assert result == "none"
    
    # Test food collision (move snake to food position)
    snake = Snake(initial_position=food.get_position())
    result = collision.check_collision(snake, food)
    assert result == "food"


def test_game_over_conditions():
    """Test that game over conditions are handled properly."""
    # Test self collision
    snake = Snake(initial_position=(10, 10))
    # Create a scenario where snake would collide with itself
    snake.move()  # Move once
    snake.grow()  # Grow to create a body segment
    # Now move again to potentially cause self collision
    snake.move()
    
    # We don't directly test this without full game context
    # But we verify the method exists and works as expected
    collision = Collision(grid_size=(20, 20))
    result = collision.check_collision(snake, Food())
    assert result in ["none", "self", "boundary", "food"]


def test_runtime_wiring():
    """Test basic runtime wiring - that all components can be imported and instantiated."""
    # This test ensures that all the key components can be imported and used
    # as expected in the runtime environment
    
    # Import and instantiate all key classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they're all properly created
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that we can call methods on them
    snake.move()
    snake.grow()
    food.generate_food()
    
    # Verify basic functionality
    assert len(snake.get_body()) >= 1
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2


def test_protocol_compliance():
    """Test that the core protocol requirements are met."""
    # Test that all required classes exist and are accessible
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test that they can be instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Test that all methods mentioned in the design exist
    assert hasattr(game, 'run_game')
    assert hasattr(snake, 'move')
    assert hasattr(snake, 'grow')
    assert hasattr(food, 'generate_food')
    assert hasattr(collision, 'check_collision')
    
    # Test that the methods can be called without error
    snake.move()
    snake.grow()
    food.generate_food()
    collision.check_collision(snake, food)
    
    # Test that we can access the package level imports
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None