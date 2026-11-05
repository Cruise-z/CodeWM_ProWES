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
    assert isinstance(game, Game)


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert isinstance(snake, Snake)
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    assert food is not None
    assert isinstance(food, Food)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    assert collision is not None
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move in the correct direction."""
    snake = Snake((100, 100))
    
    # Move right initially
    snake.move()
    assert snake.head == (110, 100)
    
    # Change direction and move
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (110, 90)
    
    # Move left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 90)
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake((100, 100))
    
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Length should have increased by 1
    assert len(snake.segments) == initial_length + 1
    assert snake.segments[-1] == (100, 100)  # Tail should be at previous head position


def test_food_regeneration():
    """Test that food can be regenerated at a new position."""
    food = Food(800, 600)
    
    old_position = food.position
    
    # Regenerate food
    food.regenerate([(100, 100)])
    
    # Position should be different
    assert food.position != old_position


def test_boundary_collision():
    """Test that boundary collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Test valid position (within boundaries)
    assert not collision.check_boundary_collision((100, 100))
    
    # Test invalid positions (outside boundaries)
    assert collision.check_boundary_collision((-10, 100))
    assert collision.check_boundary_collision((800, 100))
    assert collision.check_boundary_collision((100, -10))
    assert collision.check_boundary_collision((100, 600))


def test_self_collision():
    """Test that self-collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Create a snake with overlapping segments
    snake_segments = [(100, 100), (110, 100), (100, 100)]  # Head overlaps with segment
    
    # Test collision detection
    assert collision.check_self_collision((100, 100), snake_segments)
    
    # Test no collision when head doesn't overlap
    assert not collision.check_self_collision((120, 100), snake_segments)


def test_food_collision():
    """Test that food collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Test collision when head is at food position
    assert collision.check_food_collision((100, 100), (100, 100))
    
    # Test no collision when head is not at food position
    assert not collision.check_food_collision((100, 100), (110, 100))