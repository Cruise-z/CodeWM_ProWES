"""
Protocol-level test for the Snake game.

This test ensures basic runtime wiring and one small core rule are working correctly.
It focuses on the integration between the main components without relying on UI elements.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game(grid_width=10, grid_height=10, cell_size=20)
    
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_width == 10
    assert game._grid_height == 10
    assert game._cell_size == 20


def test_snake_initialization():
    """Test that the Snake object initializes with correct default values."""
    snake = Snake()
    
    assert snake.segments == [(10, 10)]
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)  # Right direction by default


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food(grid_width=20, grid_height=15)
    
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 20
    assert 0 <= food.position[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test objects
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Test self-collision detection when snake hasn't moved yet
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['snake_self_collision'] is False
    assert result['food_consumption'] is False
    assert result['boundary_collision'] is False


def test_snake_movement():
    """Test that snake moves in the correct direction."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake
    snake.move()
    
    # Check that head has moved one step right (default direction)
    expected_new_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake(initial_position=(5, 5))
    
    # Store initial segments count
    initial_length = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    # Check that length increased by one
    assert len(snake.segments) == initial_length + 1


def test_food_generation():
    """Test that food can be generated at a new position."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Store initial food position
    initial_position = food.position
    
    # Generate new food (avoiding current snake position)
    food.generate_food(snake.segments)
    
    # Check that position changed
    assert food.position != initial_position


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create snake at boundary
    snake = Snake(initial_position=(0, 5))  # At left boundary
    food = Food(grid_width=10, grid_height=10)
    
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['boundary_collision'] is True


def test_food_consumption():
    """Test food consumption detection."""
    snake = Snake(initial_position=(5, 5))
    food = Food(grid_width=10, grid_height=10)
    
    # Position food at snake head
    food._position = (5, 5)
    
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['food_consumption'] is True


def test_main_function_integration():
    """Test the main function wiring - ensuring all components work together."""
    # This test doesn't actually run the full game but ensures imports work
    # and basic composition is correct
    
    # Import and create objects
    game = Game(grid_width=10, grid_height=10)
    
    # Verify components were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify basic method access
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    assert hasattr(game, '_handle_keydown')
    assert hasattr(game, '_update_state')
    assert hasattr(game, '_render')
    
    # Verify snake methods
    assert hasattr(game._snake, 'move')
    assert hasattr(game._snake, 'grow')
    assert hasattr(game._snake, 'change_direction')
    
    # Verify food methods
    assert hasattr(game._food, 'generate_food')
    
    # Verify collision methods
    assert hasattr(game._collision, 'check_collision')
    assert hasattr(game._collision, 'check_snake_self_collision')
    assert hasattr(game._collision, 'check_food_consumption')
    assert hasattr(game._collision, 'check_boundary_collision')


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Test self-collision
    snake = Snake(initial_position=(5, 5))
    snake._segments = [(5, 5), (4, 5), (3, 5), (5, 5)]  # Head collides with body
    food = Food(grid_width=10, grid_height=10)
    
    collision = Collision()
    result = collision.check_collision(snake, food, 10, 10)
    
    assert result['snake_self_collision'] is True