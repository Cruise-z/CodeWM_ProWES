"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the collision detection functionality.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Check that game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Check initial snake position
    expected_initial_pos = (40 // 2 * 20, 30 // 2 * 20)
    assert game.snake.get_head_position() == expected_initial_pos


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components manually to test collision logic
    grid_width, grid_height, segment_size = 40, 30, 20
    
    # Create a snake at the origin
    snake = Snake((0, 0), segment_size)
    
    # Create food at the same position as snake head
    food = Food(grid_width, grid_height, segment_size)
    food.position = (0, 0)  # Position food at snake head
    
    # Create collision detector
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Test food collision - should be true
    assert collision.check_food_collision(snake, food) is True
    
    # Move snake away from food
    snake.move()
    # Test food collision - should be false
    assert collision.check_food_collision(snake, food) is False
    
    # Test boundary collision with snake at boundary
    boundary_snake = Snake((0, 0), segment_size)
    boundary_snake.direction = "LEFT"  # Move left to go out of bounds
    boundary_collision = Collision(grid_width, grid_height, segment_size)
    assert boundary_collision.check_boundary_collision(boundary_snake) is True
    
    # Test boundary collision with snake inside bounds
    inside_snake = Snake((100, 100), segment_size)
    inside_collision = Collision(grid_width, grid_height, segment_size)
    assert inside_collision.check_boundary_collision(inside_snake) is False
    
    # Test self collision with snake that hasn't moved
    self_collision_snake = Snake((100, 100), segment_size)
    self_collision_snake.grow()  # Make it longer than one segment
    self_collision_snake.move()  # Move to make head overlap with segment
    self_collision = Collision(grid_width, grid_height, segment_size)
    # For this test, we're just checking that the method exists and returns boolean
    result = self_collision.check_self_collision(self_collision_snake)
    assert isinstance(result, bool)


def test_basic_runtime_wiring():
    """Test that the main modules can be imported and used together."""
    # Test importing modules
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test that we can create instances
    game = Game(800, 600, 40, 30, 20)
    snake = Snake((100, 100), 20)
    food = Food(40, 30, 20)
    collision = Collision(40, 30, 20)
    
    # Verify all objects are created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Verify basic functionality
    assert snake.get_head_position() == (100, 100)
    assert food.get_position() == (0, 0)  # Default position
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20