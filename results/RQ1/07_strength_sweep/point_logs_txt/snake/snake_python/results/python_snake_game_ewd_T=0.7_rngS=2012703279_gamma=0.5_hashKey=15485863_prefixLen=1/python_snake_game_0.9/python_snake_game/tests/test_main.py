"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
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
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.body) == 1
    assert snake.head == (10, 10)
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 20)
    assert food is not None
    assert food.position is not None


def test_collision_detection():
    """Test the collision detection functionality."""
    # Create a simple game scenario
    game = Game(20, 20)
    
    # Test boundary collision
    snake = game.snake
    snake._body = [(0, 0)]  # Head at boundary
    snake._direction = "LEFT"  # Moving left into boundary
    
    result = Collision.check_collision(snake, game.food, 20, 20)
    assert result is True
    
    # Test self collision
    snake._body = [(5, 5), (6, 5), (5, 5)]  # Head collides with body
    result = Collision.check_collision(snake, game.food, 20, 20)
    assert result is True
    
    # Test no collision
    snake._body = [(5, 5), (6, 5), (7, 5)]
    result = Collision.check_food_collision(snake, game.food)
    assert result is False


def test_game_loop_basic():
    """Test basic game loop functionality."""
    game = Game(20, 20)
    
    # Run one iteration of the game loop
    result = game.run_game()
    
    # Should not be game over after one move
    assert game.game_over is False
    assert result is None
    
    # Verify snake moved
    assert len(game.snake.body) == 1  # Snake should still have one segment


def test_snake_movement():
    """Test snake movement functionality."""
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
    """Test snake growth functionality."""
    snake = Snake((5, 5))
    
    # Grow the snake
    snake.grow()
    
    # Move to trigger growth
    snake.change_direction("RIGHT")
    snake.move()
    
    # Should have grown
    assert len(snake.body) == 2
    
    # Grow again
    snake.grow()
    snake.move()
    
    # Should have grown again
    assert len(snake.body) == 3


def test_food_generation():
    """Test food generation functionality."""
    food = Food(10, 10)
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    new_position = food.position
    
    # Position should be different (though very unlikely to be the same)
    # Just ensuring it doesn't crash and generates a valid position
    assert new_position is not None
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert all(isinstance(coord, int) for coord in new_position)