"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring protocol compliance.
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
    # Verify food position is within grid bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 15


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision(20, 15)
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    initial_position = snake.get_position()
    
    # Move the snake
    snake.move()
    
    # Check that position changed according to direction
    new_position = snake.get_position()
    assert new_position != initial_position
    # Default direction is right (1, 0), so X should increase by 1
    assert new_position[0] == initial_position[0] + 1
    assert new_position[1] == initial_position[1]


def test_snake_growth():
    """Test that snake can grow when instructed."""
    snake = Snake((5, 5))
    initial_segments = snake.get_segments()
    
    # Grow the snake
    snake.grow()
    
    # Check that segments increased
    new_segments = snake.get_segments()
    assert len(new_segments) == len(initial_segments) + 1
    # Last segment should be the same as the previous last segment
    assert new_segments[-1] == initial_segments[-1]


def test_food_generation():
    """Test that food can be generated at valid positions."""
    food = Food(10, 10)
    snake_segments = [(2, 2), (2, 3), (2, 4)]
    
    # Generate food avoiding snake segments
    food.generate_food(snake_segments)
    
    # Verify food position is valid and not overlapping with snake
    food_pos = food.get_position()
    assert 0 <= food_pos[0] < 10
    assert 0 <= food_pos[1] < 10
    assert food_pos not in snake_segments


def test_collision_with_wall():
    """Test collision detection with walls."""
    collision = Collision(10, 10)
    snake = Snake((-1, 5))  # Head positioned outside left wall
    
    # Check collision with left wall
    assert collision.check_collision_with_wall(snake) is True
    
    # Move snake inside bounds
    snake = Snake((5, 5))
    assert collision.check_collision_with_wall(snake) is False
    
    # Check collision with top wall
    snake = Snake((5, -1))
    assert collision.check_collision_with_wall(snake) is True
    
    # Check collision with right wall
    snake = Snake((10, 5))
    assert collision.check_collision_with_wall(snake) is True
    
    # Check collision with bottom wall
    snake = Snake((5, 10))
    assert collision.check_collision_with_wall(snake) is True


def test_collision_with_self():
    """Test collision detection with self."""
    snake = Snake((5, 5))
    # Create a snake that will collide with itself after some moves
    snake._segments = [(5, 5), (6, 5), (7, 5), (7, 6), (7, 5)]  # Self-colliding setup
    
    collision = Collision(10, 10)
    assert collision.check_collision_with_self(snake) is True
    
    # Create a snake without self-collision
    snake._segments = [(5, 5), (6, 5), (7, 5)]
    assert collision.check_collision_with_self(snake) is False


def test_collision_with_food():
    """Test collision detection with food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head position
    
    collision = Collision(10, 10)
    assert collision.check_collision_with_food(snake, food) is True
    
    # Place food elsewhere
    food._position = (10, 10)
    assert collision.check_collision_with_food(snake, food) is False


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that all components can work together
    game = Game()
    
    # Verify all required components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify that we can call methods without errors
    # This doesn't test behavior but just ensures no import/runtime errors
    assert callable(game._handle_keydown)
    assert callable(game._update_game_state)
    assert callable(game._draw_game)
    
    # Verify game state is properly initialized
    assert game._game_over is False
    assert game._score == 0