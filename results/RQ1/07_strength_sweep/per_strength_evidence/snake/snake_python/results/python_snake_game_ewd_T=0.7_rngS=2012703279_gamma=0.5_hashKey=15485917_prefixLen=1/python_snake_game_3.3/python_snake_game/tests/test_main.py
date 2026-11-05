"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main components without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, grid_size=20, initial_snake_length=3)
    
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_size == 20
    assert game._initial_snake_length == 3
    assert game._game_over == False
    assert game._score == 0
    assert game._snake is not None
    assert game._food is not None


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    
    expected_body = [(100, 100), (99, 100), (98, 100)]
    assert snake.body == expected_body
    assert snake.head == (100, 100)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(screen_width=800, screen_height=600, grid_size=20)
    
    assert food._screen_width == 800
    assert food._screen_height == 600
    assert food._grid_size == 20
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection_with_food():
    """Test collision detection between snake head and food."""
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert Collision.check_collision_with_food(snake_head, food_position) == True
    
    food_position = (150, 150)
    assert Collision.check_collision_with_food(snake_head, food_position) == False


def test_collision_detection_with_walls():
    """Test collision detection with game boundaries."""
    # Inside bounds
    snake_head = (100, 100)
    assert Collision.check_collision_with_walls(snake_head, 800, 600, 20) == False
    
    # Outside left bound
    snake_head = (-10, 100)
    assert Collision.check_collision_with_walls(snake_head, 800, 600, 20) == True
    
    # Outside top bound
    snake_head = (100, -10)
    assert Collision.check_collision_with_walls(snake_head, 800, 600, 20) == True
    
    # Outside right bound
    snake_head = (810, 100)
    assert Collision.check_collision_with_walls(snake_head, 800, 600, 20) == True
    
    # Outside bottom bound
    snake_head = (100, 610)
    assert Collision.check_collision_with_walls(snake_head, 800, 600, 20) == True


def test_collision_detection_with_self():
    """Test collision detection with self."""
    snake_body = [(100, 100), (99, 100), (98, 100)]
    snake_head = (100, 100)
    
    assert Collision.check_collision_with_self(snake_body, snake_head) == True
    
    snake_head = (150, 150)
    assert Collision.check_collision_with_self(snake_body, snake_head) == False


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    
    # Move right initially
    snake.move()
    expected_body = [(101, 100), (100, 100), (99, 100)]
    assert snake.body == expected_body
    
    # Change direction up and move
    snake.change_direction((0, -1))
    snake.move()
    expected_body = [(101, 99), (101, 100), (100, 100)]
    assert snake.body == expected_body


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake(initial_position=(100, 100), initial_length=3)
    
    # Grow the snake
    snake.grow()
    expected_body = [(100, 100), (99, 100), (98, 100), (97, 100)]
    assert snake.body == expected_body


def test_food_generation():
    """Test food generation logic."""
    food = Food(screen_width=800, screen_height=600, grid_size=20)
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    new_position = food.position
    
    # Should have a different position (may be the same due to randomness, but let's test the method works)
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_game_over_conditions():
    """Test various game over conditions."""
    game = Game(screen_width=800, screen_height=600, grid_size=20, initial_snake_length=3)
    
    # Test collision with walls
    game._snake = Snake(initial_position=(0, 0), initial_length=1)
    game._snake.change_direction((-1, 0))  # Move left to hit wall
    game._update_game_state()
    assert game._game_over == True
    
    # Reset game
    game._restart_game()
    assert game._game_over == False
    assert game._score == 0
    assert game._snake is not None
    assert game._food is not None


def test_basic_runtime_wiring():
    """Test that all modules can be imported and connected properly."""
    # This test ensures that the imports and basic wiring work
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test creating a simple game instance
    game = Game()
    assert game is not None
    
    # Test that the core modules can be instantiated
    snake = Snake(initial_position=(100, 100))
    food = Food(screen_width=800, screen_height=600)
    collision = Collision()
    
    assert snake is not None
    assert food is not None
    assert collision is not None