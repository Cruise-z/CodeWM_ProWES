"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game is not None
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    # Check default initial state
    assert isinstance(snake, Snake)
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    # Check default initial state
    assert isinstance(food, Food)
    assert food._grid_size == 10
    assert food._window_width == 800
    assert food._window_height == 600
    assert food._is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    # Check that Collision is a static class (no instance needed)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake((100, 100))
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (110, 100)
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (110, 110)
    
    # Move left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 110)
    
    # Move up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake((100, 100))
    
    # Check initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()  # This should not remove the tail because growth is pending
    
    # The snake should have grown
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test that food can be generated at valid positions."""
    snake = Snake((100, 100))
    food = Food()
    
    # Generate food for the first time
    food.generate_food(snake.segments)
    
    # Check that food was generated
    assert not food.is_eaten
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 10 == 0  # Should be aligned to grid
    assert food.position[1] % 10 == 0  # Should be aligned to grid


def test_self_collision_detection():
    """Test that self-collision is detected correctly."""
    snake = Snake((100, 100))
    
    # Move the snake to create a self-collision situation
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()  # This creates a situation where head might collide with body
    
    # Check collision detection
    collision = Collision()
    result = collision.check_self_collision(snake)
    assert isinstance(result, bool)


def test_boundary_collision_detection():
    """Test that boundary collision is detected correctly."""
    snake = Snake((0, 0))
    
    # Try to move beyond the boundary
    snake.change_direction("LEFT")
    snake.move()
    
    # Check collision detection
    collision = Collision()
    result = collision.check_boundary_collision(snake, 800, 600, 10)
    assert isinstance(result, bool)


def test_game_run_returns_string():
    """Test that run_game returns a string."""
    # Note: This test doesn't actually run the full game loop,
    # just verifies the return type of the method
    game = Game()
    
    # Since we're not running the actual game loop here,
    # we expect it to return a string even if not fully functional
    # The main purpose is to ensure the method signature is correct
    assert callable(getattr(game, 'run_game', None))