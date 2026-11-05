"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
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
    
    # Check that game components are properly initialized
    assert game is not None
    assert isinstance(game, Game)
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    # Check default initial state
    assert isinstance(snake, Snake)
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    # Check default initial state
    assert isinstance(food, Food)
    assert food._grid_size == 10
    assert food._window_width == 800
    assert food._window_height == 600
    assert food._is_eaten is True


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    # Check that Collision is a static class (no instance needed)
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake()
    
    # Store initial position
    initial_head = snake.head
    
    # Move right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Check that head moved right
    assert snake.head[0] == initial_head[0] + 10
    assert snake.head[1] == initial_head[1]


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake()
    
    # Store initial segments count
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Check that snake grew
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    snake = Snake()
    food = Food()
    
    # Generate food
    food.generate_food(snake.segments)
    
    # Check that food was generated
    assert food.is_eaten is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_self_collision_detection():
    """Test that self collision is detected correctly."""
    snake = Snake()
    
    # Change direction to make snake move into itself
    snake.change_direction("DOWN")
    snake.move()  # Move down to create a segment
    
    # Change direction to make snake move back into itself
    snake.change_direction("UP")
    snake.move()  # This should cause a self collision
    
    # Check collision detection
    collision = Collision()
    assert collision.check_self_collision(snake) is True


def test_boundary_collision_detection():
    """Test that boundary collision is detected correctly."""
    # Create a snake near the boundary
    snake = Snake(initial_position=(0, 0))
    
    # Change direction to move towards boundary
    snake.change_direction("LEFT")
    snake.move()
    
    # Check collision detection
    collision = Collision()
    result = collision.check_boundary_collision(snake, 800, 600, 10)
    assert result is True


def test_food_collision_detection():
    """Test that food collision is detected correctly."""
    snake = Snake()
    food = Food()
    
    # Place food at snake's head position
    food._position = snake.head
    food._is_eaten = False
    
    # Check collision detection
    collision = Collision()
    result = collision.check_food_collision(snake, food)
    assert result is True


def test_game_run():
    """Test that the game can be run without errors (basic functionality)."""
    # Just test that we can create and run the game
    # Note: This test doesn't actually run the full game loop due to UI dependencies
    game = Game(window_width=800, window_height=600, grid_size=10)
    
    # Verify game state
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._grid_size == 10
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)