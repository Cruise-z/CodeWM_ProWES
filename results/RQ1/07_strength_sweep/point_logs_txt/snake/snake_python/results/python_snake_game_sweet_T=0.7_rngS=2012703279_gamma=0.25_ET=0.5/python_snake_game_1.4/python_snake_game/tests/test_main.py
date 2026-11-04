"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be properly imported and instantiated, and that basic game logic works.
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


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    assert food is not None
    assert isinstance(food, Food)


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_game_components_are_accessible():
    """Test that Game can provide access to its components."""
    game = Game()
    
    snake = game.get_snake()
    food = game.get_food()
    collision = game.get_collision()
    
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move correctly."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_position = snake.get_position()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved
    new_position = snake.get_position()
    assert new_position != initial_position
    
    # Check that the snake has the correct direction (right by default)
    expected_new_position = (initial_position[0] + 1, initial_position[1])
    assert new_position == expected_new_position


def test_snake_growth():
    """Test that the snake can grow when eating food."""
    snake = Snake((5, 5))
    
    # Store initial segments count
    initial_segments = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake grew
    new_segments = len(snake.get_segments())
    assert new_segments == initial_segments + 1


def test_food_generation():
    """Test that food can be generated at new positions."""
    food = Food(10, 10)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Check that the food position changed
    new_position = food.get_position()
    assert new_position != initial_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test wall collision (outside boundaries)
    wall_position = (-1, 5)
    assert collision.check_wall_collision(wall_position) is True
    
    # Test wall collision (inside boundaries)
    valid_position = (5, 5)
    assert collision.check_wall_collision(valid_position) is False
    
    # Test food collision (snake head at food position)
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move snake to food position
    food_pos = food.get_position()
    snake_head = snake.get_position()
    
    # Manually set snake head to food position for testing
    snake._segments = [food_pos] + snake._segments[1:]
    
    # Check that the collision is detected
    assert collision.check_food_collision(snake, food) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    game = Game(10, 10)
    
    # Test self collision (by making snake collide with itself)
    snake = game.get_snake()
    snake._segments = [(5, 5), (5, 6), (5, 7), (5, 6)]  # Create a self collision
    
    # Check that self collision is detected
    collision = game.get_collision()
    assert collision.check_self_collision(snake) is True
    
    # Test wall collision (snake head goes out of bounds)
    snake._segments = [(10, 5)]  # Position outside grid
    assert collision.check_wall_collision(snake.get_position()) is True
    
    # Check that game over flag is set
    assert game.is_game_over() is True