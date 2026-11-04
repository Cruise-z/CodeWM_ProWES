"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(10, 10)
    
    assert game.width == 10
    assert game.height == 10
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_movement():
    """Test that the snake can move in all directions."""
    snake = Snake((5, 5))
    
    # Test moving right
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (6, 5)
    
    # Test moving down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (6, 6)
    
    # Test moving left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (5, 6)
    
    # Test moving up
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (5, 5)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake((5, 5))
    
    # Initially snake should have one segment
    assert len(snake.body) == 1
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # After growing and moving, snake should have 2 segments
    assert len(snake.body) == 2
    assert snake.body[0] == (6, 5)  # Head position
    assert snake.body[1] == (5, 5)  # Tail position


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    # Food position should be within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # New position should be different (very unlikely to be the same)
    # But we'll just check it's still within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_detection():
    """Test collision detection logic."""
    # Test boundary collision
    snake = Snake((0, 5))  # At left boundary
    snake.change_direction("LEFT")
    snake.move()
    
    # Should collide with boundary
    assert Collision.check_collision(snake, Food(10, 10), 10, 10) == True
    
    # Test self collision
    snake = Snake((5, 5))
    snake.change_direction("UP")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    snake.change_direction("RIGHT")
    snake.move()
    
    # Snake should collide with itself
    assert Collision.check_collision(snake, Food(10, 10), 10, 10) == True


def test_food_collision():
    """Test food collision detection."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    
    # Should detect collision
    assert Collision.check_food_collision(snake, food) == True
    
    # Move snake away
    snake.move()
    # Should not detect collision
    assert Collision.check_food_collision(snake, food) == False


def test_game_update():
    """Test the game update logic."""
    game = Game(10, 10)
    
    # Initially game should not be over
    assert game.is_game_over() == False
    
    # Move snake to trigger boundary collision
    game.change_snake_direction("LEFT")
    game.update()
    
    # Game should be over after boundary collision
    assert game.is_game_over() == True


def test_runtime_wiring():
    """Test that all components can be imported and used together."""
    # This test ensures that the imports work correctly and components
    # can be instantiated and used together without errors
    
    # Import all necessary classes
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Create instances
    game = Game(5, 5)
    snake = Snake((2, 2))
    food = Food(5, 5)
    
    # Test basic operations
    snake.change_direction("RIGHT")
    snake.move()
    assert snake.head == (3, 2)
    
    # Test collision detection
    assert Collision.check_collision(snake, food, 5, 5) == False
    
    # Test food collision
    food._position = (3, 2)
    assert Collision.check_food_collision(snake, food) == True
    
    # Test game update
    game.update()
    assert game.is_game_over() == False