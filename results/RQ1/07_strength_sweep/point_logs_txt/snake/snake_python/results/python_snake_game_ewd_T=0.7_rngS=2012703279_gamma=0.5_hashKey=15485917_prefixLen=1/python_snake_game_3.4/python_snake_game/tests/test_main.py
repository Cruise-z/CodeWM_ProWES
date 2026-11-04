"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 3)
    
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600)
    
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_detection_with_food():
    """Test collision detection between snake and food."""
    # Create a snake at position (100, 100)
    snake = Snake((100, 100), 1)
    # Create food at the same position
    food = Food(800, 600)
    food._position = (100, 100)
    
    result = Collision.check_collision_with_food(snake, food)
    assert result is True


def test_collision_detection_with_walls():
    """Test collision detection with walls."""
    # Create a snake near the top-left corner
    snake = Snake((0, 0), 1)
    # Create a game with standard screen size
    game = Game()
    
    result = Collision.check_collision_with_walls(snake, game._screen_width, 
                                                 game._screen_height, game._grid_size)
    assert result is True


def test_collision_detection_with_self():
    """Test collision detection with self."""
    # Create a snake with a body that intersects itself
    snake = Snake((100, 100), 3)
    # Manually create a self-intersection
    snake._body = [(100, 100), (120, 100), (100, 100)]
    
    result = Collision.check_collision_with_self(snake)
    assert result is True


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    original_body = snake.body.copy()
    
    # Move the snake
    snake.move()
    
    # Check that the body has shifted
    assert len(snake.body) == 3
    assert snake.head == (120, 100)  # Should have moved right by grid_size (20)


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    original_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the body has grown
    assert len(snake.body) == original_length + 1
    assert snake.head == (100, 100)  # Head remains unchanged


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake((100, 100), 3)
    original_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    assert snake._direction != original_direction
    assert snake._direction == (0, -1)


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600)
    original_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    assert food.position != original_position


def test_basic_runtime_wiring():
    """Test that all core modules can be imported and instantiated together."""
    # This test verifies that the imports and basic instantiation work
    try:
        game = Game()
        snake = Snake((100, 100), 3)
        food = Food(800, 600)
        collision = Collision()
        
        # Verify all objects were created
        assert game is not None
        assert snake is not None
        assert food is not None
        assert collision is not None
        
        # Verify that the modules can interact
        assert Collision.check_collision_with_food(snake, food) is False
        assert Collision.check_collision_with_walls(snake, 800, 600) is False
        assert Collision.check_collision_with_self(snake) is False
        
    except Exception as e:
        pytest.fail(f"Basic runtime wiring failed: {e}")