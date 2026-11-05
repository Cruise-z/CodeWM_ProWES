"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify default values
    assert game._grid_size == (20, 20)
    assert game._window_size == (800, 600)
    assert game._score == 0
    assert game._game_over is False


def test_snake_movement_and_growth() -> None:
    """Test basic snake movement and growth functionality."""
    # Create a snake at a known position
    initial_position = (5, 5)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.body) == 1
    
    # Test movement
    snake.move()
    expected_head = (6, 5)  # Moving right by default
    assert snake.head == expected_head
    
    # Test growth
    snake.grow()
    snake.move()  # This should now grow the snake
    
    # After growing and moving, body should have 3 segments
    assert len(snake.body) == 3
    assert snake.head == (7, 5)


def test_food_generation() -> None:
    """Test food generation and collision avoidance."""
    grid_size = (10, 10)
    food = Food(grid_size)
    
    # Verify initial food position is within grid
    pos = food.position
    assert 0 <= pos[0] < grid_size[0]
    assert 0 <= pos[1] < grid_size[1]
    
    # Test generating food avoiding snake body
    snake_body = [(0, 0), (1, 0), (2, 0)]
    food.generate_food(snake_body)
    
    # New food position should not collide with snake body
    assert food.position not in snake_body


def test_collision_detection() -> None:
    """Test basic collision detection logic."""
    grid_size = (10, 10)
    collision = Collision(grid_size)
    
    # Test boundary checking
    assert collision.check_boundaries((5, 5)) is True  # Within bounds
    assert collision.check_boundaries((-1, 5)) is False  # Out of bounds
    assert collision.check_boundaries((5, 10)) is False  # Out of bounds
    
    # Test food collision
    snake_head = (3, 3)
    food_position = (3, 3)
    assert collision.check_food_collision(snake_head, food_position) is True
    
    food_position = (4, 3)
    assert collision.check_food_collision(snake_head, food_position) is False
    
    # Test self collision
    snake_body = [(3, 3), (4, 3), (5, 3)]
    assert collision.check_self_collision(snake_head, snake_body) is True
    
    snake_head = (0, 0)
    assert collision.check_self_collision(snake_head, snake_body) is False


def test_headless_game_functionality() -> None:
    """Test core game logic without requiring pygame initialization."""
    # Create game with minimal setup
    game = Game(grid_size=(5, 5), window_size=(250, 250))
    
    # Test that game components are accessible
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Test initial snake state
    initial_snake_body = game._snake.body
    assert len(initial_snake_body) == 1
    assert initial_snake_body[0] == (100, 100)  # Default initial position
    
    # Test food generation works
    food_position = game._food.position
    assert 0 <= food_position[0] < 5
    assert 0 <= food_position[1] < 5
    
    # Test collision detection works
    collision = game._collision
    assert collision.check_boundaries((2, 2)) is True
    assert collision.check_boundaries((-1, 2)) is False