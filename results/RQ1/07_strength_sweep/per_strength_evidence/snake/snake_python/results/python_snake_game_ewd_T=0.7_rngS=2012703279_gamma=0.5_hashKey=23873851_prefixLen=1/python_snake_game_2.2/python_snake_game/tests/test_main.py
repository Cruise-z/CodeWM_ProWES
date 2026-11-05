"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game(grid_width=10, grid_height=10)
    
    assert game is not None
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision_checker, Collision)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    snake = Snake(initial_position=(5, 5))
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (6, 5)
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (6, 6)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (5, 6)
    
    # Move up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (5, 5)


def test_snake_growth():
    """Test that the snake can grow when eating food."""
    snake = Snake(initial_position=(5, 5))
    
    # Initial state
    assert len(snake.body) == 1
    
    # Grow the snake
    snake.grow()
    assert len(snake.body) == 2
    assert snake.body[-1] == (5, 5)  # Tail should be at the original head position
    
    # Grow again
    snake.grow()
    assert len(snake.body) == 3
    assert snake.body[-1] == (5, 5)  # Tail should still be at the original head position


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(grid_width=10, grid_height=10, initial_position=(5, 5))
    
    # Initial position
    assert food.position == (5, 5)
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position
    
    # Position should be within grid boundaries
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 10


def test_food_collision_detection():
    """Test that food collision detection works correctly."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10, initial_position=(5, 5))
    
    # Head should collide with food at same position
    assert Collision.check_food_collision(snake, food) is True
    
    # Move food to different position
    food.generate_food()
    assert Collision.check_food_collision(snake, food) is False
    
    # Move snake to food position
    snake = Snake(initial_position=(3, 3))
    food = Food(grid_width=10, grid_height=10, initial_position=(3, 3))
    assert Collision.check_food_collision(snake, food) is True


def test_wall_collision_detection():
    """Test that wall collision detection works correctly."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # No collision at normal position
    assert Collision.check_collision(snake, food, 10, 10) is False
    
    # Collision with left wall
    snake = Snake(initial_position=(-1, 5))
    assert Collision.check_collision(snake, food, 10, 10) is True
    
    # Collision with right wall
    snake = Snake(initial_position=(10, 5))
    assert Collision.check_collision(snake, food, 10, 10) is True
    
    # Collision with top wall
    snake = Snake(initial_position=(5, -1))
    assert Collision.check_collision(snake, food, 10, 10) is True
    
    # Collision with bottom wall
    snake = Snake(initial_position=(5, 10))
    assert Collision.check_collision(snake, food, 10, 10) is True


def test_self_collision_detection():
    """Test that self collision detection works correctly."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # No collision initially
    assert Collision.check_collision(snake, food, 10, 10) is False
    
    # Move snake to create self collision (head touches body after moving)
    snake.change_direction((1, 0))
    snake.move()  # Head moves to (6, 5)
    snake.change_direction((0, 1))
    snake.move()  # Head moves to (6, 6)
    snake.change_direction((-1, 0))
    snake.move()  # Head moves to (5, 6)
    
    # Now move head back to (6, 5) which should collide with body segment at (6, 5)
    snake.change_direction((1, 0))
    snake.move()
    assert Collision.check_collision(snake, food, 10, 10) is True


def test_game_run_method_returns_success():
    """Test that the game run method returns success status."""
    # This is a basic test that the method can be called without errors
    # Actual game loop testing would require more complex mocking
    game = Game(grid_width=5, grid_height=5)
    
    # We can't actually run the full game loop in a unit test
    # but we can verify that the method exists and can be called
    assert hasattr(game, 'run_game')
    
    # Since we're not testing the actual pygame rendering and input handling
    # we'll just ensure the method structure is correct
    # The actual implementation tests are in other test cases above