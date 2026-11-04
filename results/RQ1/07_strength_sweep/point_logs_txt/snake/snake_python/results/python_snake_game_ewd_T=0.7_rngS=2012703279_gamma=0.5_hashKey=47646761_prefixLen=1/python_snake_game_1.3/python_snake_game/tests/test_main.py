"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')


def test_snake_import_and_instantiation():
    """Test that the Snake class can be imported and instantiated."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')


def test_food_import_and_instantiation():
    """Test that the Food class can be imported and instantiated."""
    food = Food(800, 600)
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')


def test_collision_import_and_instantiation():
    """Test that the Collision class can be imported and instantiated."""
    collision = Collision(800, 600)
    assert collision is not None
    assert hasattr(collision, '_screen_width')
    assert hasattr(collision, '_screen_height')
    assert hasattr(collision, '_grid_size')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((100, 100))
    initial_position = snake.get_position()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved
    new_position = snake.get_position()
    assert new_position != initial_position
    assert new_position == (110, 100)  # Should move right by 10 units


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((100, 100))
    initial_segments = snake.get_segments()
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake grew
    new_segments = snake.get_segments()
    assert len(new_segments) == len(initial_segments) + 1
    assert new_segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_food_generation():
    """Test food generation functionality."""
    food = Food(800, 600)
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed
    new_position = food.get_position()
    assert new_position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food(800, 600)
    
    # Test snake-food collision (should be false initially)
    food_pos = food.get_position()
    snake_head = snake.get_position()
    assert snake_head != food_pos
    
    # Test boundary collision (should be false initially)
    assert not collision.check_snake_boundary_collision(snake)
    
    # Test self collision (should be false initially)
    assert not collision.check_snake_self_collision(snake)


def test_game_initialization():
    """Test that game initialization sets up components correctly."""
    game = Game(800, 600)
    
    # Check that all components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Check that game state variables are initialized
    assert game._game_running is False
    assert game._score == 0
    
    # Check that pygame display is set up
    assert game._screen is not None
    assert game._clock is not None