"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default values."""
    game = Game()
    
    assert game is not None
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    snake = Snake((10, 7), (1, 0))
    
    assert snake is not None
    assert snake.get_head() == (10, 7)
    assert snake.get_direction() == (1, 0)
    assert len(snake.get_body()) == 1


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    food = Food(20, 15)
    
    assert food is not None
    assert food.get_position() is not None


def test_collision_check_no_collision():
    """Test collision detection when no collision occurs."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Set food position to be different from snake head
    food._position = (0, 0)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["head_collision"] is False
    assert result["wall_collision"] is False
    assert result["food_collision"] is False


def test_collision_check_wall_collision():
    """Test collision detection when snake hits the wall."""
    snake = Snake((-1, 5))  # Head outside left boundary
    food = Food(10, 10)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["wall_collision"] is True


def test_collision_check_self_collision():
    """Test collision detection when snake collides with itself."""
    snake = Snake((5, 5))
    # Create a snake body that will cause head collision
    snake._body = [(5, 5), (4, 5), (5, 5)]  # Head collides with middle segment
    food = Food(10, 10)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["head_collision"] is True


def test_collision_check_food_collision():
    """Test collision detection when snake eats food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    # Position food at snake head
    food._position = (5, 5)
    
    result = Collision.check_collision(snake, food, 10, 10)
    
    assert result["food_collision"] is True


def test_game_reset():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    
    # Reset game
    game.reset_game()
    
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_run_method_exists():
    """Test that the run_game method exists in Game class."""
    game = Game()
    
    # Should have a run_game method
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_move():
    """Test that snake can move in the default direction."""
    snake = Snake((5, 5))
    
    initial_body = snake.get_body().copy()
    
    # Move snake
    snake.move()
    
    # Body should have moved
    assert snake.get_body() != initial_body
    assert snake.get_head() == (6, 5)  # Moving right by default


def test_snake_change_direction():
    """Test that snake can change direction properly."""
    snake = Snake((5, 5), (1, 0))  # Start moving right
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    assert snake.get_direction() == (0, -1)


def test_snake_grow():
    """Test that snake grows when grow method is called."""
    snake = Snake((5, 5))
    
    initial_length = len(snake.get_body())
    
    # Grow snake
    snake.grow()
    
    # Move snake to see if tail is preserved
    snake.move()
    
    # Should have grown by one segment
    assert len(snake.get_body()) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at new positions."""
    food = Food(10, 10)
    
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (probabilistically)
    assert food.get_position() != initial_position


def test_game_over_detection():
    """Test that game over is detected correctly."""
    snake = Snake((0, 0))  # At wall
    food = Food(10, 10)
    
    game_over = Collision.check_game_over(snake, food, 10, 10)
    
    assert game_over is True


def test_food_eaten_detection():
    """Test that food eaten detection works correctly."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Same position
    
    eaten = Collision.check_food_eaten(snake, food)
    
    assert eaten is True