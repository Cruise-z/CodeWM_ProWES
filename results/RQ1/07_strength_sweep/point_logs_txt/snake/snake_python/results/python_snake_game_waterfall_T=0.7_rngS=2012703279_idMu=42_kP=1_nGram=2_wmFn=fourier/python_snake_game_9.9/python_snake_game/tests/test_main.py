"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(20, 15)
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake((10, 10))
    
    # Initial position
    assert snake.head == (10, 10)
    assert snake.direction == (1, 0)  # Moving right by default
    
    # Move right
    snake.move()
    assert snake.head == (11, 10)
    
    # Change direction up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (11, 9)
    
    # Change direction left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (10, 9)
    
    # Change direction down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (10, 10)


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(20, 15)
    
    # Food should be initialized at some position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(20, 15)
    snake = Snake((5, 5))
    food = Food(20, 15)
    
    # No collisions initially
    assert not collision.check_wall_collision(snake)
    assert not collision.check_self_collision(snake)
    assert not collision.check_food_collision(snake, food)
    
    # Test wall collision (head out of bounds)
    snake_bad = Snake((-1, 5))
    assert collision.check_wall_collision(snake_bad)
    
    # Test food collision (same position)
    food.position = (5, 5)  # Set food to same position as snake head
    assert collision.check_food_collision(snake, food)
    

def test_game_state_updates():
    """Test that game state updates correctly during play."""
    game = Game(20, 15)
    
    # Initial state
    assert not game.game_over
    assert game.score == 0
    
    # Move snake once to get it going
    game._snake.move()
    
    # Check that game hasn't ended yet
    assert not game.game_over
    
    # Check that score remains unchanged
    assert game.score == 0