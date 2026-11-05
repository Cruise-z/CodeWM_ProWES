"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    assert food is not None
    assert hasattr(food, '_position')
    assert hasattr(food, '_board_width')
    assert hasattr(food, '_board_height')


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    assert collision is not None
    assert hasattr(collision, '_board_width')
    assert hasattr(collision, '_board_height')


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake((100, 100))
    
    # Test initial position
    assert snake.head == (100, 100)
    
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
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    snake.move()
    
    # Should have grown
    assert len(snake.segments) == 2
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Should have grown again
    assert len(snake.segments) == 3


def test_food_generation():
    """Test that food can be generated at new positions."""
    food = Food(800, 600)
    
    initial_position = food.position
    food.generate_food()
    
    # Position should change after generation
    assert food.position != initial_position


def test_boundary_collision():
    """Test that boundary collisions are detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((0, 0))
    
    # Move snake to boundary
    snake.change_direction("LEFT")
    snake.move()
    
    # Check for boundary collision
    result = collision.check_collision(snake, Food())
    assert result == "BOUNDARY"


def test_self_collision():
    """Test that self-collisions are detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    
    # Create a situation where snake will collide with itself
    snake.change_direction("RIGHT")
    snake.move()
    snake.change_direction("DOWN")
    snake.move()
    snake.change_direction("LEFT")
    snake.move()
    
    # This should create a self-collision
    result = collision.check_collision(snake, Food())
    assert result == "SELF"


def test_food_consumption():
    """Test that food consumption is detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food(800, 600)
    
    # Position food at snake head
    food._position = (100, 100)
    
    # Check for food consumption
    result = collision.check_collision(snake, food)
    assert result == "FOOD"