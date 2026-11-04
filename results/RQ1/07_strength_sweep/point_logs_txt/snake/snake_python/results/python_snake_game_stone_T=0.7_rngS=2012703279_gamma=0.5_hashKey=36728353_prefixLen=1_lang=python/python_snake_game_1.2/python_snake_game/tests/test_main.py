"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    assert isinstance(game, Game)
    
    snake = Snake()
    assert isinstance(snake, Snake)
    
    food = Food()
    assert isinstance(food, Food)
    
    collision = Collision()
    assert isinstance(collision, Collision)


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake((5, 5))
    
    # Verify initial state
    assert snake.head == (5, 5)
    assert len(snake.body) == 1
    
    # Move snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify movement
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # No growth yet
    
    # Move snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify movement
    assert snake.head == (6, 6)
    assert len(snake.body) == 1  # No growth yet


def test_core_rule_food_generation():
    """Test that food can be generated at random positions."""
    # Create food with specific dimensions
    food = Food(10, 10)
    
    # Verify initial position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food position
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Position should have changed
    assert old_pos != new_pos


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create components
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Create collision checker
    collision = Collision()
    
    # Test no collision when snake and food are apart
    assert not collision.check_food_collision(snake, food)
    
    # Test collision when snake head is at food position
    food._position = (5, 5)  # Move food to snake head position
    assert collision.check_food_collision(snake, food)
    
    # Test wall collision
    snake_wall = Snake((-1, 5))  # Head outside left boundary
    assert snake_wall.check_collision(10, 10)  # Should detect collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game(15, 15)
    
    # Verify properties
    assert game.score == 0
    assert game._width == 15
    assert game._height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._running


def test_game_score_tracking():
    """Test that the game correctly tracks score."""
    game = Game()
    
    # Initial score should be 0
    assert game.score == 0
    
    # Simulate eating food
    game._snake.grow()
    game._score += 10
    
    # Score should be updated
    assert game.score == 10


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((0, 0))
    
    # Initially snake has one segment
    assert len(snake.body) == 1
    
    # Grow snake
    snake.grow()
    
    # Snake should have growth pending
    # Next move should add a segment
    snake.move()
    
    # After moving, snake should have 2 segments
    assert len(snake.body) == 2


def test_snake_direction_change():
    """Test that snake changes direction properly."""
    snake = Snake((5, 5))
    
    # Initial direction should be RIGHT
    assert snake.direction == "RIGHT"
    
    # Change direction to UP
    snake.change_direction("UP")
    assert snake.direction == "UP"
    
    # Try to reverse direction (should not change)
    snake.change_direction("DOWN")
    assert snake.direction == "UP"  # Should remain unchanged


def test_food_position_bounds():
    """Test that food positions stay within bounds."""
    food = Food(5, 5)
    
    # Generate multiple food positions
    for _ in range(100):
        old_pos = food.position
        food.generate_food()
        new_pos = food.position
        
        # Verify position is within bounds
        assert 0 <= new_pos[0] < 5
        assert 0 <= new_pos[1] < 5
        assert old_pos != new_pos  # Should be different positions