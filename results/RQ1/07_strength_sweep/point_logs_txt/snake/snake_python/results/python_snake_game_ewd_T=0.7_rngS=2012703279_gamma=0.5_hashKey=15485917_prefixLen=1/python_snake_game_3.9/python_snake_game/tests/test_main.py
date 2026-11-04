"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 3)
    
    assert snake is not None
    assert snake.head == initial_pos
    assert len(snake.body) == 3
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_grid_size')
    assert hasattr(food, '_position')


def test_collision_wall_detection():
    """Test wall collision detection logic."""
    # Test collision with left wall
    assert Collision.check_collision_with_walls((0, 100), 800, 600, 20) == True
    
    # Test collision with top wall
    assert Collision.check_collision_with_walls((100, 0), 800, 600, 20) == True
    
    # Test collision with right wall
    assert Collision.check_collision_with_walls((800, 100), 800, 600, 20) == True
    
    # Test collision with bottom wall
    assert Collision.check_collision_with_walls((100, 600), 800, 600, 20) == True
    
    # Test no collision
    assert Collision.check_collision_with_walls((100, 100), 800, 600, 20) == False


def test_collision_food_detection():
    """Test food collision detection logic."""
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert Collision.check_collision_with_food(snake_head, food_position) == True
    
    food_position = (120, 100)
    assert Collision.check_collision_with_food(snake_head, food_position) == False


def test_collision_self_detection():
    """Test self collision detection logic."""
    # Snake body with head overlapping with body segment
    snake_body = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    assert Collision.check_collision_with_self(snake_body) == True
    
    # Snake body with no self collision
    snake_body = [(100, 100), (80, 100), (60, 100), (40, 100)]
    
    assert Collision.check_collision_with_self(snake_body) == False


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    
    # Store initial body
    initial_body = snake.body
    
    # Move the snake
    snake.move()
    
    # Check that head moved in the current direction (right)
    expected_head = (120, 100)  # 100 + 20 (grid size)
    assert snake.head == expected_head
    
    # Check that tail was removed
    assert len(snake.body) == 3
    assert snake.body[-1] == initial_body[-2]  # Last segment becomes second to last


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    
    # Store initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake grew by one segment
    assert len(snake.body) == initial_length + 1
    assert snake.body[-1] == snake.body[-2]  # Last segment duplicates


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake((100, 100), 3)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Change direction to down
    snake.change_direction((0, 1))
    assert snake._direction == (0, 1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, -1))  # This would be 180-degree turn
    assert snake._direction == (0, 1)


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    snake_body = [(100, 100), (80, 100), (60, 100)]
    
    # Generate food ensuring it doesn't collide with snake
    food.generate_food(snake_body)
    
    # Check that food position is not in snake body
    assert food.position not in snake_body
    
    # Check that food position is within screen bounds
    assert 0 <= food.position[0] < 800
    assert 0 <= food.position[1] < 600


def test_basic_runtime_wiring():
    """Test that the basic runtime components can be imported and instantiated."""
    # This test verifies that all modules can be imported and instantiated properly
    
    # Test importing from the package
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test instantiation
    game = Game()
    snake = Snake((100, 100))
    food = Food(800, 600, 20)
    collision = Collision()
    
    # Verify instances
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)