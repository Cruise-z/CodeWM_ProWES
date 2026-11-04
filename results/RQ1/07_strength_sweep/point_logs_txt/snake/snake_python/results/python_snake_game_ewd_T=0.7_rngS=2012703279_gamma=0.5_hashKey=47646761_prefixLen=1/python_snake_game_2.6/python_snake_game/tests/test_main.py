"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized with initial positions."""
    # Arrange
    initial_position = [(10, 7), (9, 7), (8, 7)]
    
    # Act
    snake = Snake(initial_position)
    
    # Assert
    assert snake is not None
    assert snake.head == (10, 7)
    assert snake.segments == initial_position


def test_food_initialization():
    """Test that the Food class can be initialized with grid dimensions."""
    # Arrange
    grid_width = 20
    grid_height = 15
    
    # Act
    food = Food(grid_width, grid_height)
    
    # Assert
    assert food is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert 0 <= food.position[0] < grid_width
    assert 0 <= food.position[1] < grid_height


def test_collision_wall_detection():
    """Test that wall collision is detected correctly."""
    # Arrange
    grid_width = 10
    grid_height = 10
    snake = Snake([(0, 5)])  # Head at left edge
    
    # Act & Assert
    assert Collision.check_wall_collision(snake, grid_width, grid_height) is True
    
    # Test with snake inside bounds
    snake_inside = Snake([(5, 5)])
    assert Collision.check_wall_collision(snake_inside, grid_width, grid_height) is False


def test_collision_self_detection():
    """Test that self collision is detected correctly."""
    # Arrange
    snake_self_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    
    # Act & Assert
    assert Collision.check_self_collision(snake_self_collision) is True
    
    # Test with snake not colliding with itself
    snake_no_collision = Snake([(5, 5), (4, 5), (3, 5)])
    assert Collision.check_self_collision(snake_no_collision) is False


def test_collision_food_detection():
    """Test that food collision is detected correctly."""
    # Arrange
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head position
    
    # Act & Assert
    assert Collision.check_food_collision(snake, food) is True
    
    # Test with snake not eating food
    food._position = (0, 0)
    assert Collision.check_food_collision(snake, food) is False


def test_game_loop_integration():
    """Test basic integration of game components in a minimal game loop."""
    # Arrange
    game = Game()
    
    # Act - Try to run a few game updates
    original_score = game.score
    original_game_over = game.game_over
    
    # Simulate a few updates
    game._snake.move()
    game._snake.change_direction((0, 1))  # Move down
    
    # Assert
    assert game.score == original_score
    assert game.game_over == original_game_over


def test_runtime_wiring():
    """Test that all core modules can be imported and used together."""
    # Arrange & Act & Assert
    # These imports should work without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation
    game = Game()
    snake = Snake([(0, 0)])
    food = Food(10, 10)
    collision = Collision()
    
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None