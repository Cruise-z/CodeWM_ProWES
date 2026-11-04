"""
Protocol test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game components
can be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # These imports are already tested by the pytest framework,
    # but we verify they work as expected
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake._direction == "RIGHT"


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    snake = Snake()
    initial_head = snake.head
    snake.move()
    # After moving, head should have changed position
    assert snake.head != initial_head
    
    # Test moving in different directions
    snake.change_direction("UP")
    snake.move()
    assert snake.head[1] < initial_head[1]  # Y coordinate should decrease


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    # Food position should be within grid boundaries
    assert 0 <= food.position[0] < 800
    assert 0 <= food.position[1] < 600


def test_collision_initialization():
    """Test that Collision can be initialized with default values."""
    collision = Collision()
    assert collision._grid_width == 800
    assert collision._grid_height == 600
    assert collision._cell_size == 10


def test_wall_collision_detection():
    """Test wall collision detection logic."""
    collision = Collision()
    
    # Test collision with left boundary
    assert collision.check_wall_collision((-1, 100)) == True
    # Test collision with top boundary
    assert collision.check_wall_collision((100, -1)) == True
    # Test collision with right boundary
    assert collision.check_wall_collision((800, 100)) == True
    # Test collision with bottom boundary
    assert collision.check_wall_collision((100, 600)) == True
    # Test no collision
    assert collision.check_wall_collision((100, 100)) == False


def test_self_collision_detection():
    """Test self collision detection logic."""
    snake = Snake()
    # Add some segments to create a scenario where self collision might occur
    snake._segments = [(100, 100), (110, 100), (120, 100)]
    
    # Head at same position as second segment - should detect collision
    collision = Collision()
    assert collision.check_self_collision((110, 100), snake.segments) == True
    
    # Head at different position - should not detect collision
    assert collision.check_self_collision((130, 100), snake.segments) == False


def test_food_collision_detection():
    """Test food collision detection logic."""
    collision = Collision()
    
    # Head at same position as food - should detect collision
    assert collision.check_food_collision((100, 100), (100, 100)) == True
    
    # Head at different position - should not detect collision
    assert collision.check_food_collision((100, 100), (110, 100)) == False


def test_game_initialization():
    """Test that Game can be initialized correctly."""
    game = Game()
    assert game.score == 0
    assert game.game_over == False
    # Verify game components are properly initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating objects and calling simple methods."""
    # Create game components
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic functionality works
    snake.move()
    snake.change_direction("UP")
    snake.grow()
    
    # Food can be generated
    original_pos = food.position
    food.generate_food(snake.segments)
    # Food position may change, but should not be the same as before
    # (this test may fail due to random chance, but very unlikely)
    # So just ensure no exception is thrown
    
    # Collision checks work
    collision.check_wall_collision((100, 100))
    collision.check_self_collision((100, 100), snake.segments)
    collision.check_food_collision((100, 100), food.position)
    
    # Game initialization works
    game = Game()
    assert game is not None
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')