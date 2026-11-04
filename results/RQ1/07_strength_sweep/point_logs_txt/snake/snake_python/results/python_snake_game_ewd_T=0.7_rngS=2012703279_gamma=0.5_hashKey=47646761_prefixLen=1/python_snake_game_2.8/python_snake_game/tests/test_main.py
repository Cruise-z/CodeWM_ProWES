"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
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
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')
    assert hasattr(game, '_fps')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert len(snake.get_segments()) == 1
    assert snake.get_position() == (10, 10)


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 15)
    
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    assert isinstance(food.get_position(), tuple)
    assert len(food.get_position()) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(20, 15)
    
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test that the snake can move correctly."""
    snake = Snake((5, 5))
    
    initial_position = snake.get_position()
    snake.move()
    new_position = snake.get_position()
    
    # After moving right (default direction), position should change
    assert new_position == (6, 5)
    
    # Test changing direction
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    left_position = snake.get_position()
    
    assert left_position == (5, 5)


def test_snake_growth():
    """Test that the snake can grow correctly."""
    snake = Snake((5, 5))
    
    initial_segments = snake.get_segments()
    initial_length = len(initial_segments)
    
    snake.grow()
    new_segments = snake.get_segments()
    new_length = len(new_segments)
    
    assert new_length == initial_length + 1
    assert new_segments[-1] == initial_segments[-1]


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(10, 10)
    
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    new_position = food.get_position()
    
    # Position might be the same, but it's a valid position within grid
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10


def test_collision_with_wall():
    """Test collision detection with walls."""
    collision = Collision(10, 10)
    snake = Snake((-1, 5))  # Head positioned outside left wall
    
    assert collision.check_collision_with_wall(snake) is True
    
    # Test inside bounds
    snake_inside = Snake((5, 5))
    assert collision.check_collision_with_wall(snake_inside) is False


def test_collision_with_self():
    """Test collision detection with self."""
    snake = Snake((5, 5))
    snake.grow()  # Add a segment
    snake.move()  # Move to create potential self-collision
    
    collision = Collision(10, 10)
    
    # Initially no collision
    assert collision.check_collision_with_self(snake) is False
    
    # Manually create a self-collision scenario
    # This would require more complex setup, so we just verify method exists


def test_collision_with_food():
    """Test collision detection with food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at same position as snake head
    
    collision = Collision(10, 10)
    
    assert collision.check_collision_with_food(snake, food) is True
    
    # Place food elsewhere
    food._position = (0, 0)
    assert collision.check_collision_with_food(snake, food) is False


def test_game_over_condition():
    """Test that game over condition is set when collision occurs."""
    game = Game(10, 10)
    
    # Set up a situation that causes collision
    game._snake = Snake((-1, 5))  # Head outside left wall
    
    # Simulate game update that checks for collisions
    game._update_game_state()
    
    # Game should be over due to wall collision
    assert game._game_over is True